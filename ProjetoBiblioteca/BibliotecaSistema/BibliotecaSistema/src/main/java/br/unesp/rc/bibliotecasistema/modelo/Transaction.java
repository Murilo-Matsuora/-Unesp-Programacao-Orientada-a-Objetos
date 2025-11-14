package br.unesp.rc.bibliotecasistema.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.commons.lang3.RandomStringUtils;

/**
 *
 * @author aluno
 */
public abstract class Transaction {
    protected String status;
    protected Book book;
    private String transactionDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
    private Client client;
    private String id = RandomStringUtils.random(5, String.valueOf(System.currentTimeMillis()));

    public Transaction() {
    }

    public Transaction(String status, Book book, Client client) {
        this.status = status;
        this.book = book;
        this.client = client;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public Client getClient() {
        return client;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    

    @Override
    public String toString() {
        return "Transaction{" + "status=" + status + ", book=" + book.getTitle() + ", transactionDate=" + transactionDate + ", client=" + client.getName() + ", id=" + id + '}';
    }

}
