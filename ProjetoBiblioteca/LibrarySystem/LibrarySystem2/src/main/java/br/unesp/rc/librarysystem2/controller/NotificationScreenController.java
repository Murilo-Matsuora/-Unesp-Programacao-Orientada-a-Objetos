/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.Client;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class NotificationScreenController {
    
    @FXML
    private ComboBox<Client> cbClients;
    
    @FXML
    private void loadClients() {
        cbClients.getItems().addAll(App.clientRep.getClientList());
    }
    
    @FXML
    private void sendViaEmail(){
        Client selectedClient = cbClients.getValue();
        if(selectedClient != null)
            UnclosableAlert.showInformationDialog("Notification Dialog", "Success!",
                "Message was sent to e-mail: " + cbClients.getValue().getEmail(), Alert.AlertType.INFORMATION);
        else
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a client.",Alert.AlertType.ERROR);
    }
    @FXML
    private void sendViaSMS(){
        Client selectedClient = cbClients.getValue();
        if(selectedClient != null)
        UnclosableAlert.showInformationDialog("Notification Dialog", "Success!",
                "Message was sent to phone number: " + cbClients.getValue().getPhoneNumber(), Alert.AlertType.INFORMATION);
        else
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please select a client.",Alert.AlertType.ERROR);
    }
    
    
    @FXML
    private void switchToMainMenu() throws IOException {
        App.setRoot("mainMenu");
    }
    
    @FXML
    private void closeNotificationScreenWindow() {
        NonClosableDialogController.handleClose();
    }
    
}
