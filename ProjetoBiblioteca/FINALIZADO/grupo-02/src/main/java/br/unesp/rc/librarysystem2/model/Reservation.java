package br.unesp.rc.librarysystem2.model;

/**
 *
 * @author aluno
 */
public class Reservation extends Transaction {
    private int priority;
    
    public Reservation() {
        
    }

    public Reservation(int priority, String status, Book book, Client client) {
        super(status, book, client);
        this.priority = priority;
    }
    
    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Book: " + super.book.getTitle() + " | Client: " + super.client.getName() + " | Priority: " + priority;
    }
    
    

    
}
