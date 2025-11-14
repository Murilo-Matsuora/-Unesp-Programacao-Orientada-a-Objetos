/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.Main;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

/**
 *
 * @author muril
 */
public class MainMenuController {   
    @FXML
    private Button loadPresetButton;
    private static boolean presetWasLoaded = false;
    
    @FXML
    private void openShowRepositories() throws IOException {
        NonClosableDialogController.openNonClosableWindow(ListOfItemsController.class, "listOfItems.fxml", "Repositories");
    }
    
    @FXML
    private void switchToBookCreation() throws IOException {
        App.setRoot("bookCreationScreen");
    }
    
    @FXML
    private void switchToClientCreation() throws IOException {
        App.setRoot("clientCreationScreen");
    }
    
    @FXML
    private void switchToTransaction() throws IOException {
        App.setRoot("transactionMenu");
    }
    
    @FXML
    private void switchToNotificationScreen() throws IOException {
        App.setRoot("notificationScreen");
    }
        
    @FXML
    private void switchToSpreadsheetCreation() throws IOException {
        App.setRoot("spreadsheetCreationScreen");
    }
    
    @FXML
    private void openTransactionMenu() {
        NonClosableDialogController.openNonClosableWindow(TransactionController.class, "transactionMenu.fxml", "Transaction Menu");
    }
    
    @FXML
    private void openReturnBookScreen() {
        NonClosableDialogController.openNonClosableWindow(TransactionController.class, "returnBookScreen.fxml", "Return Book Screen");
    }
    
    @FXML
    private void openFinePaymentScreen() {
        NonClosableDialogController.openNonClosableWindow(NotificationScreenController.class, "finePaymentScreen.fxml", "Fine Payment");
    }
    
    @FXML
    private void openSpreadsheetCreationScreen() {
        NonClosableDialogController.openNonClosableWindow(SpreadsheetCreationScreenController.class, "spreadsheetCreationScreen.fxml", "Generate Spreadsheet");
    }
    
    @FXML
    private void openNotificationScreen() {
        NonClosableDialogController.openNonClosableWindow(NotificationScreenController.class, "notificationScreen.fxml", "Notification");
    }
    
    @FXML
    private void loadPresetData(){
        if(!presetWasLoaded){
            Main.initializeDefaultData(App.clientRep, App.bookRep, App.transactionRep);
            loadPresetButton.setDisable(true);
            presetWasLoaded = true;
        }
        else
            loadPresetButton.setDisable(true);
        
    
        
    }
    
}
