package br.unesp.rc.librarysystem2.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aluno
 */
public abstract class Transaction {
    protected String status;
    protected Book book;
    private String transactionDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
    protected Client client;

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

    @Override
    public String toString() {
        return "Transaction{" + "status=" + status + ", book=" + book.getTitle() + ", transactionDate=" + transactionDate + ", client=" + client.getName() + '}';
    }

}
