package br.unesp.rc.projetoesqueleto.modelo;

import java.util.Date;

/**
 *
 * @author muril
 */
public class Autor {
    private String nome;
    private Date dataNascimento;

    public Autor() {
    }

    public Autor(String nome, Date dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }
    
    
}
