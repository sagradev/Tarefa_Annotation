package com.annotation;

import com.annotation.model.Produto;
import com.annotation.model.Usuario;
import com.annotation.util.TabelaUtil;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario(1, "Gustavo", "Gustavo@teste.com");
        Produto produto = new Produto(1, "Mousepad", 200.00);

        System.out.println("\n=== Lendo via instância ===");
        System.out.println("Tabela do usuário: " + TabelaUtil.getNomeTabela(usuario));
        System.out.println("Tabela do produto: " + TabelaUtil.getNomeTabela(produto));


        System.out.println("\n=== Lendo via Class<?> ===");
        System.out.println("Tabela de Usuario : " + TabelaUtil.getNomeTabela(Usuario.class));
        System.out.println("Tabela de Produto : " + TabelaUtil.getNomeTabela(Produto.class));


        System.out.println("\n=== Verificando presença ===");
        System.out.println("Usuario possui @Tabela? " + TabelaUtil.possuiTabela(Usuario.class));
        System.out.println("Produto possui @Tabela? " + TabelaUtil.possuiTabela(Produto.class));
        System.out.println("String possui @Tabela? " + TabelaUtil.possuiTabela(String.class));

    }
}
