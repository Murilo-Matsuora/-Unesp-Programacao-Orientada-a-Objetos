package br.unesp.rc.librarysystem2.repository;

import br.unesp.rc.librarysystem2.model.Transaction;
import br.unesp.rc.librarysystem2.model.Loan;
import br.unesp.rc.librarysystem2.model.OverdueFine;
import br.unesp.rc.librarysystem2.model.Reservation;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 *
 * @author aluno
 */
public class TransactionRepository {

    private static List<Transaction> transactions = new ArrayList<>();

    public TransactionRepository() {
    }

    public void add(Transaction transaction) {
        if (transaction.getBook().getAvailableCopies() != 0) {
            transactions.add(transaction);
            transaction.getBook().setAvailableCopies(transaction.getBook().getAvailableCopies()-1);
        } else if (transaction.getClass().equals(Reservation.class)) {
            transactions.add(transaction);
        }
    }

    public void remove(Transaction transaction) {
        transaction.getClass();
        transactions.remove(transaction);
    }

    public void print() {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    
    public <T extends Transaction> List<T> getTransactionsByClass(Class<T> clazz) {
        return transactions.stream()
                .filter(clazz::isInstance)
                .map(clazz::cast)
                .collect(Collectors.toList());
    }

    public void createLoanSpreadsheet() {
        Workbook workbook = new HSSFWorkbook();

        Sheet sheet = workbook.createSheet("excel-sheet");
        
        Row row0 = sheet.createRow(0);

        Cell lin0Col0 = row0.createCell(0);
        Cell lin0Col1 = row0.createCell(1);
        Cell lin0Col2 = row0.createCell(2);
        Cell lin0Col3 = row0.createCell(3);
        Cell lin0Col4 = row0.createCell(4);
        Cell lin0Col5 = row0.createCell(5);

        lin0Col0.setCellValue("Status");
        lin0Col1.setCellValue("Title");
        lin0Col2.setCellValue("Client");
        lin0Col3.setCellValue("Transaction date");
        lin0Col4.setCellValue("Due date");
        lin0Col5.setCellValue("Return date");
        
        List<Loan> loans = getTransactionsByClass(Loan.class);
        int i = 1;
        for (Loan l: loans) {
            Row row = sheet.createRow(i);
            row.createCell(0).setCellValue(l.getStatus());
            row.createCell(1).setCellValue(l.getBook().getTitle());
            row.createCell(2).setCellValue(l.getClient().getName());
            row.createCell(3).setCellValue(l.getTransactionDate());
            row.createCell(4).setCellValue(l.getDueDate());
            row.createCell(5).setCellValue(l.getReturnDate());
            i++;
        }
        
        try {
            FileOutputStream out = new FileOutputStream(
                    new File("loans.xls"));
            workbook.write(out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void createReservationSpreadsheet() {
        Workbook workbook = new HSSFWorkbook();

        Sheet sheet = workbook.createSheet("excel-sheet");
        
        Row row0 = sheet.createRow(0);

        Cell lin0Col0 = row0.createCell(0);
        Cell lin0Col1 = row0.createCell(1);
        Cell lin0Col2 = row0.createCell(2);
        Cell lin0Col3 = row0.createCell(3);
        Cell lin0Col4 = row0.createCell(4);

        lin0Col0.setCellValue("Status");
        lin0Col1.setCellValue("Title");
        lin0Col2.setCellValue("Client");
        lin0Col3.setCellValue("Transaction date");
        lin0Col4.setCellValue("Priority");
        
        List<Reservation> reservations = getTransactionsByClass(Reservation.class);
        int i = 1;
        for (Reservation r: reservations) {
            Row row = sheet.createRow(i);
            row.createCell(0).setCellValue(r.getStatus());
            row.createCell(1).setCellValue(r.getBook().getTitle());
            row.createCell(2).setCellValue(r.getClient().getName());
            row.createCell(3).setCellValue(r.getTransactionDate());
            row.createCell(4).setCellValue(r.getPriority());
            i++;
        }
        
        try {
            FileOutputStream out = new FileOutputStream(
                    new File("reservations.xls"));
            workbook.write(out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public static List<Loan> getLoansByBookTitle(List<Loan> oldList, String bookTitle) {
        return oldList.stream().filter(loan -> StringUtils.containsIgnoreCase(loan.getBook().getTitle(), bookTitle)).collect(Collectors.toList());
    }
    
    public static List<Loan> getLoansByClientName(List<Loan> oldList, String clientName) {
        return oldList.stream().filter(loan -> StringUtils.containsIgnoreCase(loan.getClient().getName(), clientName)).collect(Collectors.toList());
    }
    
    public List<Loan> getLoanByStatus(String status) {
        List<Loan> loans = getLoansList();
        return loans.stream().filter(loan -> StringUtils.equalsIgnoreCase(loan.getStatus(), status)).collect(Collectors.toList());
    }
    
    public List<Loan> getLoansList() {
        LocalDate today = LocalDate.now();
        List<Loan> loans = getTransactionsByClass(Loan.class);
        for(Loan l : loans){
            if(!l.getStatus().equals("Returned") && l.isOverdue(today.format(DateTimeFormatter.ISO_LOCAL_DATE))){
                l.setStatus("Overdue");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate dueDate = LocalDate.parse(l.getDueDate(), formatter);
                OverdueFine fine = new OverdueFine(OverdueFine.calculateFine(ChronoUnit.DAYS.between(today, dueDate)), "Not paid");
                l.setOverdueFine(fine);
            }
        
        }
        return loans;
    }
    
    public static List<Loan> getLoanByPaid(List<Loan> oldList, String paid) {
        return oldList.stream().filter(loan -> StringUtils.equalsIgnoreCase(loan.getOverdueFine().getPaid(), paid)).collect(Collectors.toList());
    }
    
    
    
    public List<Reservation> getReservationsByBookTitle(String bookTitle) {
        List<Reservation> reservations = getTransactionsByClass(Reservation.class);
        return reservations.stream().filter(reservation -> reservation.getBook().getTitle().equals(bookTitle)).collect(Collectors.toList());
    }
    
    public List<Reservation> getReservationsList() {
        return getTransactionsByClass(Reservation.class);
    }
    
    public static Reservation getHighestPriorityReservation(List<Reservation> reservations){
        Iterator<Reservation> iterator = reservations.iterator();
        Reservation highestPriority = reservations.getFirst();
        Reservation r;
        while(iterator.hasNext()){
            r = iterator.next();;
            if(r.getPriority()<highestPriority.getPriority()){
                highestPriority = r;
            }
        }
        return highestPriority;
    }
    
    public int getReservationsPriority(String bookTitle) {
        int lowestPriority = 0;
        for(Reservation r : getReservationsByBookTitle(bookTitle)){
            if(r.getPriority() > lowestPriority)
                lowestPriority = r.getPriority();
        }
        return lowestPriority+1;
    }
    
    public void lowerPrioritiesByOne(String bookTitle){
        for(Reservation r : getReservationsByBookTitle(bookTitle)){
            r.setPriority(r.getPriority()-1);
        }
    }
    
    
}
