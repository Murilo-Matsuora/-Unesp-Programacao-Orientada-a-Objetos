package br.unesp.rc.bibliotecasistema.modelo;

/**
 *
 * @author aluno
 */
public class Reservation extends Transaction {
    private int order;
    
    public Reservation() {
        
    }

    public Reservation(int order, String status, Book book, Client client) {
        super(status, book, client);
        this.order = order;
    }
    
    public int getOrder() {
        return order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    
}
