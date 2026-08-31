package com.example.convidaja.infrastructure.arquivo.apachepoi.services;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.dtos.AdicionarConvidadoDto;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.ConvidadoInvalidoDto;
import com.example.convidaja.exceptions.GeracaoArquivoException;
import com.example.convidaja.exceptions.LeituraArquivoException;
import com.example.convidaja.utils.DataUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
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

    @Override
    public String getArquivoConvidadosExtensao() {
        return ".xlsx";
    }

    @Override
    public String getArquivoConvidadosFormato() {
        return """
                <table style="border-collapse: collapse; width: 100%; max-width: 600px;">
                                    <tr>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            <b>Nome</b>
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            <b>E-mail</b>
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            <b>Confirmado</b>
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            <b>Notificar</b>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Pedro
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            pedro@email.com
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Sim
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Não
                                        </td>
                                    </tr>
                                    <tr>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Joyce
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            joyce@email.com
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Não
                                        </td>
                                        <td style="border: 1px solid #ddd; padding: 8px;">
                                            Sim
                                        </td>
                                    </tr>
                                </table>""";
    }

    @Override
    public ArquivoDto gerarArquivoConvidadosInvalidos(List<ConvidadoInvalidoDto> convidadoInvalidoDtoList) {
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Convidados");

            // Cabeçalho
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Nome");
            header.createCell(1).setCellValue("E-mail");
            header.createCell(2).setCellValue("Confirmado");
            header.createCell(3).setCellValue("Data de resposta");
            header.createCell(4).setCellValue("Notificar");
            header.createCell(5).setCellValue("Observação");

            // Dados
            for (int i = 1; i <= convidadoInvalidoDtoList.size(); i++) {
                ConvidadoInvalidoDto convidadoInvalido = convidadoInvalidoDtoList.get(i - 1);
                AdicionarConvidadoDto adicionarConvidado = convidadoInvalido.adicionarConvidadoDto();
                ConvidadoDto convidado = adicionarConvidado.convidadoDto();
                Row row = sheet.createRow(i);
                row.createCell(0).setCellValue(convidado.nome());
                row.createCell(1).setCellValue(convidado.email());
                row.createCell(2).setCellValue(convidado.confirmado() != null && convidado.confirmado() ? "Sim" : "Não");
                row.createCell(3).setCellValue(convidado.dataResposta() == null ? null : DataUtil.getDataHoraFormatada(convidado.dataResposta()));
                row.createCell(4).setCellValue(adicionarConvidado.notificar());
                row.createCell(5).setCellValue(convidadoInvalido.observacao());
            }

            workbook.write(out);
            return new ArquivoDto(new ByteArrayInputStream(out.toByteArray()), ".xlsx");
        }
        catch (IOException e) {
            log.error(Arrays.toString(e.getStackTrace()));
            throw new GeracaoArquivoException();
        }
    }

    @Override
    public List<AdicionarConvidadoDto> getConvidados(Long evento, ByteArrayInputStream file) {
        try (Workbook workbook = new XSSFWorkbook(file)) {
            DataFormatter formatter = new DataFormatter();
            List<AdicionarConvidadoDto> adicionarConvidados = new ArrayList<>();
            Sheet sheet = workbook.getSheetAt(0);

            boolean cabecalho = true;
            for (Row row : sheet) {

                if (cabecalho) {
                    cabecalho = false;
                    continue;
                }

                int colNum = 0;
                String nome = "";
                String email = "";
                boolean confirmado = false;
                boolean notificar = false;
                for (var cell : row) {
                    if (colNum == 0)
                        nome = formatter.formatCellValue(cell);
                    if (colNum == 1)
                        email = formatter.formatCellValue(cell);
                    if (colNum == 2)
                        confirmado = "Sim".equals(formatter.formatCellValue(cell));
                    if (colNum == 3)
                        notificar = "Sim".equals(formatter.formatCellValue(cell));
                    colNum++;
                }

                ConvidadoDto convidadoDto = new ConvidadoDto(null, evento, nome, email, confirmado, null);
                AdicionarConvidadoDto adicionarConvidado = new AdicionarConvidadoDto(convidadoDto, notificar);
                adicionarConvidados.add(adicionarConvidado);
            }

            return adicionarConvidados;
        }
        catch (IOException e) {
            log.error(Arrays.toString(e.getStackTrace()));
            throw new LeituraArquivoException();
        }
    }
}
