package com.desiena.concesionaria.service;

import java.text.Normalizer;
import java.util.Locale;

/** Arma slugs como "ford-focus-2018-7": sin tildes, en minúsculas y con guiones. */
public final class SlugGenerator {

    private SlugGenerator() {
    }

    public static String generar(String... partes) {
        StringBuilder sb = new StringBuilder();
        for (String parte : partes) {
            if (parte == null) {
                continue;
            }
            String limpio = Normalizer.normalize(parte, Normalizer.Form.NFD)
                    .replaceAll("\\p{M}", "")
                    .toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9]+", "-")
                    .replaceAll("^-+|-+$", "");
            if (limpio.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append('-');
            }
            sb.append(limpio);
        }
        return sb.toString();
    }
}
