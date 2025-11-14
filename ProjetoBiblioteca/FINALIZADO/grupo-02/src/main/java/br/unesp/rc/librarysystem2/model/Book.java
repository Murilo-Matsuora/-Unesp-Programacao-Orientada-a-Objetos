package br.unesp.rc.librarysystem2.model;

/**
 *
 * @author aluno
 */
public class Book {
    private String title;
    private int publicationYear;
    private String author;
    private int availableCopies;
    private String genre;

    public Book() {
    }

    public Book(String title, int publicationYear, String author, int availableCopies, String genre) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.author = author;
        this.availableCopies = availableCopies;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
    
    public void increaseAvailableCopies() {
        this.availableCopies = availableCopies + 1;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return title + " (Author: " + author + ", Publication Year: " + publicationYear + ", Available Copies: " + availableCopies + ")";
        //return "Book{" + "title=" + title + ", publicationYear=" + publicationYear + ", author=" + author + ", availableCopies=" + availableCopies + ", genre=" + genre + '}';
    }
    
    
}

