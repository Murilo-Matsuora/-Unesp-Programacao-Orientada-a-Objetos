package br.unesp.rc.bibliotecasistema.modelo;

import br.unesp.rc.bibliotecasistema.repositorio.TransactionRepository;
import br.unesp.rc.bibliotecasistema.repositorio.BookRepository;

/**
 *
 * @author aluno
 */
public class LibraryService {
    private BookRepository books;
    private TransactionRepository transactions;
    private Notification notification;

    public LibraryService() {
    }

    public LibraryService(BookRepository books, TransactionRepository transactions, Notification notification) {
        this.books = books;
        this.transactions = transactions;
        this.notification = notification;
    }
    
    /*
    public void addTransacion(){
        transactions.add
        notification.sendMessage("Transaction registred.")
    }
    */
    
}
