/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.model.Book;
import br.unesp.rc.librarysystem2.model.Client;
import br.unesp.rc.librarysystem2.model.Loan;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.OverdueFine;
import br.unesp.rc.librarysystem2.model.Reservation;
import javafx.scene.control.Alert;

/**
 *
 * @author muril
 */
public class TransactionController {
    
    @FXML
    private ComboBox<Book> cbLoanBooks;
    
    @FXML
    private ComboBox<Client> cbLoanClients;
    
    LocalDate today = LocalDate.now();
    LocalDate tenDaysLater = today.plusDays(10);
    
    @FXML
    private void loadLoanBooks() {
        cbLoanBooks.getItems().clear();
        cbLoanBooks.getItems().addAll(App.bookRep.getAvailableBooksList());
    }
    
    @FXML
    private void loadLoanClients() {
        cbLoanClients.getItems().clear();
        cbLoanClients.getItems().addAll(App.clientRep.getClientList());
    }
    
    @FXML
    private void switchToMainMenu() throws IOException {
        App.setRoot("mainMenu");
    }
    
    @FXML
    private void makeLoan(){
        Book selectedBook = cbLoanBooks.getValue();
        Client selectedClient = cbLoanClients.getValue();
        if (selectedBook != null && selectedClient != null) {
            Loan loan = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "On loan", selectedBook, selectedClient);
            loan.setOverdueFine(new OverdueFine(OverdueFine.calculateFine(0),"Not paid"));
            System.out.println(loan);
            App.transactionRep.add(loan);
            UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Loan was successfully registered.",Alert.AlertType.INFORMATION);
//            cbLoanBooks.setValue(null);
//            cbLoanClients.setValue(null);
            loadLoanBooks();
        } else {
            System.out.println("Please select a book and a client.");
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a book and a client.",Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private ComboBox<Book> cbReservationBooks;
    
    @FXML
    private ComboBox<Client> cbReservationClients;
    
    @FXML
    private void loadReservationBooks() {
        cbReservationBooks.getItems().clear();
        cbReservationBooks.getItems().addAll(App.bookRep.getNotAvailableBooksList());
    }
    
    @FXML
    private void loadReservationClients() {
        cbReservationClients.getItems().clear();
        cbReservationClients.getItems().addAll(App.clientRep.getClientList());
    }
    
    @FXML
    private void makeReservation(){
        Book selectedBook = cbReservationBooks.getValue();
        Client selectedClient = cbReservationClients.getValue();
        if (selectedBook != null && selectedClient != null) {
            Reservation reservation = new Reservation(App.transactionRep.getReservationsPriority(selectedBook.getTitle()), "Unavailable", selectedBook, selectedClient);
            
            App.transactionRep.add(reservation);
            UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Reservation was successfully registered.",Alert.AlertType.INFORMATION);
//            cbReservationBooks.setValue(null);
//            cbReservationClients.setValue(null);
            loadLoanBooks();
        } else {
            System.out.println("Please select a book and a client.");
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a book and a client.",Alert.AlertType.ERROR);
        }
    }
        
    @FXML
    private void closeTransactionMenuWindow() {
        NonClosableDialogController.handleClose();
    }
}
