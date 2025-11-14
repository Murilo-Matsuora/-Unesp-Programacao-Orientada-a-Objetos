/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.Book;
import br.unesp.rc.librarysystem2.model.Client;
import br.unesp.rc.librarysystem2.model.Loan;
import br.unesp.rc.librarysystem2.model.Reservation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class ListOfItemsController{

    @FXML
    private VBox clientsVBox;

    @FXML
    private TitledPane clientsTitledPane;
    
    @FXML
    private VBox booksVBox;

    @FXML
    private TitledPane booksTitledPane;
    
    @FXML
    private VBox loansVBox;

    @FXML
    private TitledPane loansTitledPane;
    
    @FXML
    private VBox reservationsVBox;

    @FXML
    private TitledPane reservationsTitledPane;

    @FXML
    public void initialize() {
        clientsTitledPane.expandedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                printClients();
            }
        });
        booksTitledPane.expandedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                printBooks();
            }
        });
        loansTitledPane.expandedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                printLoans();
            }
        });
        reservationsTitledPane.expandedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                printReservations();
            }
        });
        
    }
    
    @FXML
    private void printClients() {
        clientsVBox.getChildren().clear(); // Clear previous content
        for (Client c : App.clientRep.getClientList()) {
            Label clientLabel = new Label(c.toString());
            clientLabel.setMaxWidth(598);
            clientLabel.setWrapText(true);
            clientsVBox.getChildren().add(clientLabel);
        }
    }
    
    @FXML
    private void printBooks() {
        booksVBox.getChildren().clear(); // Clear previous content
        for (Book b : App.bookRep.getBookList()) {
            Label bookLabel = new Label(b.toString());
            bookLabel.setMaxWidth(598);
            bookLabel.setWrapText(true);
            booksVBox.getChildren().add(bookLabel);
        }
    }
    
    @FXML
    private void printLoans() {
        loansVBox.getChildren().clear(); // Clear previous content
        for (Loan l : App.transactionRep.getLoansList()) {
            Label loanLabel = new Label(l.toString());
            loanLabel.setMaxWidth(598);
            loanLabel.setWrapText(true);
            loansVBox.getChildren().add(loanLabel);
        }
    }
    
    @FXML
    private void printReservations() {
        reservationsVBox.getChildren().clear(); // Clear previous content
        for (Reservation  r : App.transactionRep.getReservationsList()) {
            Label reservationLabel = new Label(r.toString());
            reservationLabel.setMaxWidth(598);
            reservationLabel.setWrapText(true);
            reservationsVBox.getChildren().add(reservationLabel);
        }
    }
    
}
