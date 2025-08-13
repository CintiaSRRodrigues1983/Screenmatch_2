package br.com.alura.screenmatch.model;

import javax.xml.transform.TransformerFactoryConfigurationError;

public enum Categoria {
    ACAO ("Action"),
    ROMANCE ("Romance"),
    COMEDIA ("Comedy"),
    DRAMA ("Drama"),
    CRIME ("Crime"),
    AVENTURA("Adventure"),
    SUSPENSE("Thriller"),
    TERROR("Horror"),
    FICCAO_CIENTIFICA("Sci-Fi"),
    FANTASIA("Fantasy"),
    ANIMACAO("Animation"),
    DOCUMENTARIO("Documentary"),
    MUSICAL("Musical"),
    GUERRA("War"),
    HISTORICO("History"),
    BIOGRAFIA("Biography"),
    POLICIAL("Mystery"),
    THRILLER("Thriller"),
    COMEDIA_ROMANTICA("Romantic Comedy"),
    ACAO_AVENTURA("Action & Adventure"),
    DRAMA_CRIMINAL("Crime Drama");


    private String categoriaOmdb;
    private String categoriaPortugues;

    Categoria(String categoriaOmdb, String categoriaPortugues){
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaPortugues = categoriaPortugues;
    }

    Categoria(String action) {
    }

    public static Categoria fromString(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }

    public static Categoria fromPortugues(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaPortugues.equalsIgnoreCase(text)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
}
