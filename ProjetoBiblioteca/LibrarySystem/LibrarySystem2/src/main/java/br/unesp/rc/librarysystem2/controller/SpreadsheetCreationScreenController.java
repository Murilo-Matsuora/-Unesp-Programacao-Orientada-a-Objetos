/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class SpreadsheetCreationScreenController {
    
    @FXML
    private CheckBox checkbLoan;
    @FXML
    private CheckBox checkbReservation;

    @FXML
    private void onOKButtonClicked(){
        if(!checkbLoan.isSelected() && !checkbReservation.isSelected()){
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select an item.",Alert.AlertType.ERROR);
        }
        else{
            if(checkbLoan.isSelected()){
                App.transactionRep.createLoanSpreadsheet();
            }
            if(checkbReservation.isSelected()){
                App.transactionRep.createReservationSpreadsheet();
            }
            UnclosableAlert.showInformationDialog("Notification Dialog", "Success!",
                    "Spreadsheet successfully created.", Alert.AlertType.INFORMATION);
        }
    }
    @FXML
    private void switchToMainMenu() {
        try {
            App.setRoot("mainMenu");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    @FXML
    private void closeSpreadsheetCreationWindow() {
        NonClosableDialogController.handleClose();
    }
}
