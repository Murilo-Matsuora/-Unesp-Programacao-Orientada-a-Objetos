package br.unesp.rc.bibliotecasistema.repositorio;

import br.unesp.rc.bibliotecasistema.modelo.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author aluno
 */
public class BookRepository {
    private static List<Book> books = new ArrayList<>();

    public BookRepository() {
    }
    
    public void add(Book book) {
        books.add(book);
    }
    
    public void print() {
        for (Book b : books) {
            System.out.println(b.toString());
        }
    }
    public List<Book> getBooksByTitle(String title) {
        return books.stream().filter(book -> StringUtils.containsIgnoreCase(book.getTitle(), title)).collect(Collectors.toList());
    }
}
