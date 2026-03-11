package com.annotation.util;
import com.annotation.Tabela;

public class TabelaUtil {

    public static String getNomeTabela(Object objeto) {
        Class<?> classe = objeto.getClass();
        Tabela annotation = classe.getAnnotation(Tabela.class);

        if (annotation == null) {
            throw new IllegalArgumentException("A classe" + classe.getSimpleName() + "não possui a annotation @Tabela.");
        }
        return annotation.value();
    }

    public static String getNomeTabela(Class<?> classe) {
        Tabela annotation = classe.getAnnotation(Tabela.class);

        if (annotation == null) {
            throw new IllegalArgumentException("A classe " + classe.getSimpleName() + " não possui a annotation @Tabela.");
        }
        return annotation.value();
    }

    public static boolean possuiTabela(Class<?> classe) {
        return classe.isAnnotationPresent(Tabela.class);
    }
}
