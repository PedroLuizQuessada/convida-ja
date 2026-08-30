package com.example.convidaja.utils;

import java.time.LocalDateTime;

public class DataUtil {

    private DataUtil() {}

    /**
     * Retorna data e hora no formato 'DD/MM/YYYY HH:mm'.
     *
     * @param data the data
     * @return the data formatada
     */
    public static String getDataHoraFormatada(LocalDateTime data) {
        String dia = String.valueOf(data.getDayOfMonth());
        if (dia.length() == 1)
            dia = "0" + dia;

        String mes = String.valueOf(data.getMonthValue());
        if (mes.length() == 1)
            mes = "0" + mes;

        String hora = String.valueOf(data.getHour());
        if (hora.length() == 1)
            hora = "0" + hora;

        String minuto = String.valueOf(data.getMinute());
        if (minuto.length() == 1)
            minuto = "0" + minuto;

        return dia + "/" + mes + "/" + data.getYear() + " "  + hora + ":" + minuto;
    }

    /**
     * Retorna data no formato 'DD/MM/YYYY'.
     *
     * @param data the data
     * @return the data formatada
     */
    public static String getDataFormatada(LocalDateTime data) {
        String dia = String.valueOf(data.getDayOfMonth());
        if (dia.length() == 1)
            dia = "0" + dia;

        String mes = String.valueOf(data.getMonthValue());
        if (mes.length() == 1)
            mes = "0" + mes;

        return dia + "/" + mes + "/" + data.getYear();
    }

    /**
     * Retorna horário no formato 'HH:mm'.
     *
     * @param data the data
     * @return the horário formatado
     */
    public static String getHorarioFormatado(LocalDateTime data) {
        String hora = String.valueOf(data.getHour());
        if (hora.length() == 1)
            hora = "0" + hora;

        String minuto = String.valueOf(data.getMinute());
        if (minuto.length() == 1)
            minuto = "0" + minuto;

        return hora + ":" + minuto;
    }

}
