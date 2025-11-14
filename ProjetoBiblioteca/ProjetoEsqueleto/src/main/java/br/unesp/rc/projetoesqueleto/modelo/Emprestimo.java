package br.unesp.rc.projetoesqueleto.modelo;

import java.util.Date;

/**
 *
 * @author muril
 */
public class Emprestimo {
    private String status;
    private Livro livro;
    private Date dataDevolucao;

    public Emprestimo() {
    }

    public Emprestimo(String status, Livro livro, Date dataDevolucao) {
        this.status = status;
        this.livro = livro;
        this.dataDevolucao = dataDevolucao;
    }
    
    
}
