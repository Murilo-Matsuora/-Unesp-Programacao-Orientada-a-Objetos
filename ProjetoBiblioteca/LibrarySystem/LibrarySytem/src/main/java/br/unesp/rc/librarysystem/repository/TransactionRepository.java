package br.unesp.rc.librarysystem.repository;

import br.unesp.rc.librarysystem.model.Transaction;
import br.unesp.rc.librarysystem.model.Loan;
import br.unesp.rc.librarysystem.model.Reservation;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
//import javafx.scene.control.Cell;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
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

    public Optional<Transaction> getTransactionById(String id) {
        return transactions.stream().filter(transaction -> transaction.getId() == id).findFirst();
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

        lin0Col0.setCellValue("Status");
        lin0Col1.setCellValue("Title");
        lin0Col2.setCellValue("Client");
        lin0Col3.setCellValue("Transaction date");
        lin0Col4.setCellValue("Due date");
        
        List<Loan> loans = getTransactionsByClass(Loan.class);
        int i = 1;
        for (Loan l: loans) {
            Row row = sheet.createRow(i);
            row.createCell(0).setCellValue(l.getStatus());
            row.createCell(1).setCellValue(l.getBook().getTitle());
            row.createCell(2).setCellValue(l.getClient().getName());
            row.createCell(3).setCellValue(l.getTransactionDate());
            row.createCell(4).setCellValue(l.getReturnDate());
            i++;
        }
        
        try {
            FileOutputStream out = new FileOutputStream(
                    new File("biblioteca.xls"));
            workbook.write(out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
