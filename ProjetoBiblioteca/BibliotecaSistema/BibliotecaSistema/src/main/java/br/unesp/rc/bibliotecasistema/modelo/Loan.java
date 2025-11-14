package br.unesp.rc.bibliotecasistema.modelo;

import java.time.LocalDate;

/**
 *
 * @author aluno
 */
public class Loan extends Transaction {
    private String returnDate;

    public Loan() {
    }

    public Loan(String returnDate, String status, Book book, Client client) {
        super(status, book, client);
        if (book.getAvailableCopies() == 0) {
            System.out.println("Nenhuma cópia disponível. Crie uma reserva.");
        } else {
            this.returnDate = returnDate;
        }
    }
    
    public void returnBook() {
        book.setAvailableCopies(book.getAvailableCopies()+1);
        this.status = "Devolvido";
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    

    
}
