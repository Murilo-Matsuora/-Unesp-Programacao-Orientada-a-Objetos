package br.unesp.rc.bibliotecasistema;

import br.unesp.rc.bibliotecasistema.modelo.Book;
import br.unesp.rc.bibliotecasistema.modelo.Client;
import br.unesp.rc.bibliotecasistema.modelo.Loan;
import br.unesp.rc.bibliotecasistema.modelo.Reservation;
import br.unesp.rc.bibliotecasistema.repositorio.BookRepository;
import br.unesp.rc.bibliotecasistema.repositorio.TransactionRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aluno
 */
public class BibliotecaSistema {

    public static void main(String[] args) {
        Book b1 = new Book("livro1", 1989, "Alguém1", 5, "Fantasia");
        Book b2 = new Book("livro2", 1959, "Alguém2", 4, "Fantasia");
        Book b3 = new Book("livro3", 1979, "Alguém3", 2, "Fantasia");
        Client c1 = new Client("Cliente1", "524624225", "email@email", "6456345637");
        Client c2 = new Client("Cliente2", "524624225", "email@email", "6456345637");
        Client c3 = new Client("Cliente3", "524624225", "email@email", "6456345637");
        TransactionRepository tr = new TransactionRepository();
        BookRepository br = new BookRepository();
        br.add(b1);
        br.add(b2);
        br.add(b3);
        LocalDate today = LocalDate.now();
        LocalDate tenDaysLater = today.plusDays(20);
        Loan l1 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "Não entregue", b2, c3);
        tr.add(l1);
        Loan l2 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "Não entregue", b1, c2);
        tr.add(l2);
        Loan l3 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "Não entregue", b3, c1);
        tr.add(l3);
        Loan l4 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "Não entregue", b3, c1);
        tr.add(l4);
        Loan l5 = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "Não entregue", b3, c2);
        tr.add(l5);
        Reservation r1 = new Reservation(0, "Em espera", b3, c2);
        tr.add(r1);
        
        tr.print();
        br.print();
//        System.out.println(br.getBooksByTitle("livro"));
//        System.out.println(tr.getTransactionById(l2.getId()).get());
        tr.getTransactionById(l2.getId()).get().getBook().increaseAvailableCopies();
        tr.getTransactionById(l2.getId()).get().setStatus("Devolvido");
        tr.createLoanSpreadsheet();
    }
}
