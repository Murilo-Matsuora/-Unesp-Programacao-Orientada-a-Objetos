package br.unesp.rc.librarysystem2.model;

import static java.lang.Integer.parseInt;

/**
 *
 * @author aluno
 */
public class Loan extends Transaction {
    private String dueDate;
    private String returnDate;
    private OverdueFine overdueFine;

    public Loan() {
    }

    public Loan(String dueDate, String status, Book book, Client client) {
        super(status, book, client);
        this.overdueFine = new OverdueFine(0,"Fine doesn't exist");
        this.dueDate = null;
        if (book.getAvailableCopies() == 0) {
        } else {
            this.dueDate = dueDate;
        }
    }
    
     public Loan(String dueDate, String status, Book book, Client client, OverdueFine overduFine) {
        super(status, book, client);
        this.overdueFine = overduFine;
        this.dueDate = null;
        if (book.getAvailableCopies() == 0) {
        } else {
            this.dueDate = dueDate;
        }
    }
    
    public void returnBook() {
        book.setAvailableCopies(book.getAvailableCopies()+1);
        this.status = "Returned";
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public OverdueFine getOverdueFine() {
        return overdueFine;
    }

    public void setOverdueFine(OverdueFine overdueFine) {
        this.overdueFine = overdueFine;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }
    
    

    
    
    
    
    public boolean isOverdue(String currentDate){
        if(parseInt(dueDate.substring(0, 4)) < parseInt(currentDate.substring(0, 4)))
            return true;
        if(parseInt(dueDate.substring(0, 4)) > parseInt(currentDate.substring(0, 4)))
            return false;
        if(parseInt(dueDate.substring(5, 7)) < parseInt(currentDate.substring(5, 7)))
            return true;
        if(parseInt(dueDate.substring(5, 7)) > parseInt(currentDate.substring(5, 7)))
            return false;
        if(parseInt(dueDate.substring(8)) < parseInt(currentDate.substring(8)))
            return true;
        return false;
    }
    
    

    @Override
    public String toString() {
        if(overdueFine.getPrice()>0)
            if(returnDate != null)
                return "Book: " + super.book.getTitle() + " | Client: " + super.client.getName() + " | Due Date: " + dueDate + " | Return Date: " +
                        returnDate + " | Status: " + status + " | Fine: " + overdueFine.getPrice() + ", " + overdueFine.getPaid();
            else
                return "Book: " + super.book.getTitle() + " | Client: " + super.client.getName() + " | Due Date: " + dueDate  +
                        " | Status: " + status + " | Fine: " + overdueFine.getPrice() + ", " + overdueFine.getPaid();
        else
            if(returnDate != null)
                return "Book: " + super.book.getTitle() + " | Client: " + super.client.getName() + " | Due Date: " + dueDate + " | Return Date: " +
                    returnDate + " | Status: " + status;
            else
                return "Book: " + super.book.getTitle() + " | Client: " + super.client.getName() + " | Due Date: " + dueDate + 
                    " | Status: " + status;
    }

    

    
}
