package com.example.convidaja.infrastructure.arquivo.apachepoi.services;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.exceptions.GeracaoArquivoException;
import com.example.convidaja.utils.DataUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@Profile("apachepoi")
public class ArquivoConvidadosApachePoiImpl implements ArquivoConvidadosDataSource {
    @Override
    public ArquivoDto gerarArquivo(List<ConvidadoDto> convidados) {
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Convidados");

            // Cabeçalho
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Nome");
            header.createCell(1).setCellValue("E-mail");
            header.createCell(2).setCellValue("Confirmado");
            header.createCell(3).setCellValue("Data de resposta");

            // Dados
            for (int i = 1; i <= convidados.size(); i++) {
                ConvidadoDto convidado = convidados.get(i - 1);
                Row row = sheet.createRow(i);
                row.createCell(0).setCellValue(convidado.nome());
                row.createCell(1).setCellValue(convidado.email());
                row.createCell(2).setCellValue(convidado.confirmado() != null && convidado.confirmado() ? "Sim" : "Não");
                row.createCell(3).setCellValue(convidado.dataResposta() == null ? null : DataUtil.getDataHoraFormatada(convidado.dataResposta()));
            }

            workbook.write(out);
            return new ArquivoDto(new ByteArrayInputStream(out.toByteArray()), ".xlsx");
        }
        catch (IOException e) {
            log.error(Arrays.toString(e.getStackTrace()));
            throw new GeracaoArquivoException();
        }
    }
}
