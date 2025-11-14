package br.unesp.rc.projetoesqueleto.modelo;

/**
 *
 * @author muril
 */
public class Reserva {
    private Cliente cliente;
    private Livro livro;

    public Reserva() {
    }

    public Reserva(Cliente cliente, Livro livro) {
        this.cliente = cliente;
        this.livro = livro;
    }
    
    
}
