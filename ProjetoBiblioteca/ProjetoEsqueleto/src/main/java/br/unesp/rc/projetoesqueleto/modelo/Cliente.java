package br.unesp.rc.projetoesqueleto.modelo;

/**
 *
 * @author muril
 */
public class Cliente {
    private String nome;
    private String cpf;
    private Emprestimo emprestimo;

    public Cliente() {
    }

    public Cliente(String nome, String cpf, Emprestimo emprestimo) {
        this.nome = nome;
        this.cpf = cpf;
        this.emprestimo = emprestimo;
    }
    
    
}
