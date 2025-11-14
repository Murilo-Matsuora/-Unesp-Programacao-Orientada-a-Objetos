package br.unesp.rc.projetoesqueleto.modelo;

/**
 *
 * @author muril
 */
public class Livro {
    private String titulo;
    private int anoDePublicacao;
    private Autor autor;
    private int numeroDeExemplaresDisponiveis;
    private CategoriaLivro categoria;

    public Livro() {
    }

    public Livro(String titulo, int anoDePublicacao, Autor autor, int numeroDeExemplaresDisponiveis, CategoriaLivro categoria) {
        this.titulo = titulo;
        this.anoDePublicacao = anoDePublicacao;
        this.autor = autor;
        this.numeroDeExemplaresDisponiveis = numeroDeExemplaresDisponiveis;
        this.categoria = categoria;
    }
    
    
}
