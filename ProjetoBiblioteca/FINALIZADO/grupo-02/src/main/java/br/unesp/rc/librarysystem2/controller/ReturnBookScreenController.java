/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.Loan;
import br.unesp.rc.librarysystem2.model.Reservation;
import br.unesp.rc.librarysystem2.repository.TransactionRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class ReturnBookScreenController{
    
    @FXML
    private TextField tfClientName;
    
    @FXML
    private TextField tfBookTitle;
    
    @FXML
    private ComboBox<Loan> cbNotReturnedLoans;
    
    LocalDate today = LocalDate.now();
    LocalDate tenDaysLater = today.plusDays(10);
    
    
    @FXML
    private void loadNotReturnedLoans(){
        cbNotReturnedLoans.getItems().clear();
        cbNotReturnedLoans.getItems().addAll(App.transactionRep.getLoanByStatus("On loan"));
        cbNotReturnedLoans.getItems().addAll(App.transactionRep.getLoanByStatus("Overdue"));
        if(tfClientName.getText() != ""){
            cbNotReturnedLoans.getItems().setAll(TransactionRepository.getLoansByClientName(cbNotReturnedLoans.getItems(), tfClientName.getText()));
        }
        if(tfBookTitle.getText() != ""){
            cbNotReturnedLoans.getItems().setAll(TransactionRepository.getLoansByBookTitle(cbNotReturnedLoans.getItems(), tfBookTitle.getText()));
        }
     }   
    
    @FXML
    private void returnBook(){
        Loan selectedLoan = cbNotReturnedLoans.getValue();
        if(cbNotReturnedLoans.getValue() != null){
            selectedLoan.returnBook();
            selectedLoan.setStatus("Returned");
            selectedLoan.setReturnDate(today.format(DateTimeFormatter.ISO_LOCAL_DATE));
            UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Return was successfully registered.",Alert.AlertType.INFORMATION);
            
            
            List<Reservation> reservationsWithAvailableCopy = App.transactionRep.getReservationsByBookTitle(selectedLoan.getBook().getTitle());
            if(!reservationsWithAvailableCopy.isEmpty()){
                Reservation highestPriorityReservation = TransactionRepository.getHighestPriorityReservation(reservationsWithAvailableCopy);
                Loan nowAvailableCopy = new Loan(tenDaysLater.format(DateTimeFormatter.ISO_LOCAL_DATE), "On loan", highestPriorityReservation.getBook(), highestPriorityReservation.getClient());
                App.transactionRep.add(nowAvailableCopy);
                
                highestPriorityReservation.setStatus("Completed");
                App.transactionRep.remove(highestPriorityReservation);
                App.transactionRep.lowerPrioritiesByOne(highestPriorityReservation.getBook().getTitle());
                UnclosableAlert.showInformationDialog("Information Dialog", "Automatic Loan Service",
                "Because a copy of '" + selectedLoan.getBook().getTitle() +"' has been returned, an automatic loan for " + highestPriorityReservation.getClient().getName() + " was made." ,Alert.AlertType.INFORMATION);
            }
            
            loadNotReturnedLoans();
        }
        else{
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a book and a client.",Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void closeReturnBookWindow() {
        NonClosableDialogController.handleClose();
    }
}
