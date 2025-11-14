package br.unesp.rc.librarysystem2;

import br.unesp.rc.librarysystem2.model.Book;
import br.unesp.rc.librarysystem2.model.Client;
import br.unesp.rc.librarysystem2.model.Loan;
import br.unesp.rc.librarysystem2.model.OverdueFine;
import br.unesp.rc.librarysystem2.model.Reservation;
import br.unesp.rc.librarysystem2.repository.BookRepository;
import br.unesp.rc.librarysystem2.repository.ClientRepository;
import br.unesp.rc.librarysystem2.repository.TransactionRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(final String[] args) {
        
        App.launch(App.class, args);
    }
    
        public static void initializeDefaultData(ClientRepository clientRep, BookRepository bookRep, TransactionRepository transactionRep) {
        // Initialize default clients
        Client c1 = new Client("Murilo", "524.624.225-8", "murilo@email", "(11) 92234-4325");
        Client c2 = new Client("Gustavo", "590.114.889-3", "gustavo@email", "(12) 94325-1234");
        Client c3 = new Client("Guilerme", "566.121.545.-5", "guilherme@email", "(13) 98765-4321");

        clientRep.add(c1);
        clientRep.add(c2);
        clientRep.add(c3);

        // Initialize default books
        Book b1 = new Book("Título 1", 1989, "Autor 1", 5, "Fantasia");
        Book b2 = new Book("Título 2", 1959, "Autor 1", 4, "Suspense");
        Book b3 = new Book("Título 3", 1979, "Autor 1", 2, "Ficção");

        bookRep.add(b1);
        bookRep.add(b2);
        bookRep.add(b3);
        
        
        LocalDate today = LocalDate.now();
        LocalDate tenDaysLater = today.plusDays(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                
//        Empréstimo l1 é instanciado com o construtor que já recebe uma multa
        Loan l1 = new Loan("1996-06-22", "Returned", b2, c3, new OverdueFine(OverdueFine.calculateFine(ChronoUnit.DAYS.between(LocalDate.parse("1996-06-22", formatter),LocalDate.parse("2005-06-22", formatter))), "Paid"));
        l1.setReturnDate("2005-06-22");
        transactionRep.add(l1);
        
//        Empréstimo l2 ainda está sendo emprestado e não passou do prazo.
        Loan l2 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "On loan", b1, c2);
        transactionRep.add(l2);
        
//        Para o empréstimo l3 foi instanciada a multa separadamente, mas não influencia o empréstimo.
        LocalDate dueDate = LocalDate.parse("2024-06-22", formatter);
        Loan l3 = new Loan("2024-06-22", "On loan", b1, c1);
        OverdueFine fineL3 = new OverdueFine(OverdueFine.calculateFine(ChronoUnit.DAYS.between(dueDate,today)), "Paid");
        l3.setOverdueFine(fineL3);
        transactionRep.add(l3);
        
        Loan l4 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "On loan", b3, c1);
        transactionRep.add(l4);
        
        Loan l5 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "On loan", b3, c2);
        transactionRep.add(l5); //Empréstimo l5 não é adicionado ao repositório pois não há cópias o suficiente.
        
        Loan l6 = new Loan("2024-06-19", "On loan", b2, c1, new OverdueFine(OverdueFine.calculateFine(ChronoUnit.DAYS.between(LocalDate.parse("2024-06-19", formatter),today)), "Not paid"));
        transactionRep.add(l6);
        
        
        Reservation r1 = new Reservation(1, "On hold", b3, c2);
        transactionRep.add(r1);
        
        Reservation r2 = new Reservation(2, "On hold", b3, c3);
        transactionRep.add(r2);
        
        long daysBetween = ChronoUnit.DAYS.between(today, tenDaysLater);
        System.out.println("Preset Data was loaded.");
    }

}
