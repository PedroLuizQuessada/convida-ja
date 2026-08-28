package com.example.convidaja.infrastructure.input.primefaces.utils;

import org.primefaces.model.FilterMeta;
import org.springframework.context.annotation.Profile;

import java.util.Map;

@Profile("primefaces")
public class PrimeFacesUtil {

    public static String obterFiltro(
            Map<String, FilterMeta> filterBy,
            String campo) {

        if (filterBy == null) {
            return null;
        }

        FilterMeta filterMeta = filterBy.get(campo);

        if (filterMeta == null ||
                filterMeta.getFilterValue() == null) {

            return null;
        }

        String valor =
                filterMeta.getFilterValue().toString();

        return valor.isBlank() ? null : valor;
    }

}
