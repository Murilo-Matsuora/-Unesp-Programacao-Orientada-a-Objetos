/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.Loan;
import br.unesp.rc.librarysystem2.repository.TransactionRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class FinePaymentScreenController {

    @FXML
    private ComboBox<Loan> cbOverdueLoans;
    
    @FXML
    private void loadOverdueLoans(){
        cbOverdueLoans.getItems().clear();
        cbOverdueLoans.getItems().addAll(App.transactionRep.getLoanByStatus("Returned"));
        cbOverdueLoans.getItems().setAll(TransactionRepository.getLoanByPaid(cbOverdueLoans.getItems(), "Not paid"));
        if(cbOverdueLoans.getItems().isEmpty()){
            UnclosableAlert.showInformationDialog("Information Dialog", "No loans found!",
                "There are no pending fines.",Alert.AlertType.INFORMATION);
        }
    }
    
    @FXML
    private void onPayButtonClicked() {
        if(cbOverdueLoans.getValue() != null){
            cbOverdueLoans.getValue().getOverdueFine().setPaid("Paid");
            UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Payment was successfully registered.",Alert.AlertType.INFORMATION);
            cbOverdueLoans.setValue(null);
        }
        else{
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a loan.",Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void closeFinePaymentWindow() {
        NonClosableDialogController.handleClose();
    }
    
}
