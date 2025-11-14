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
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class ClientCreationScreenController {

    @FXML
    private TextField txtfName;
    @FXML
    private TextField txtfCPF;
    @FXML
    private TextField txtfEmail;
    @FXML
    private TextField txtfPhoneNumber;

    @FXML
    private void onAddClientButtonClicked() throws IOException {
        if(txtfName.getText().equals("") || txtfCPF.getText().equals("") || txtfEmail.getText().equals("") || txtfPhoneNumber.getText().equals("")){
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please complete all the fields.",Alert.AlertType.ERROR);
            return;
        }

        String name = txtfName.getText();
        String cpf = txtfCPF.getText();
        String email = txtfEmail.getText();
        String phoneNumber = txtfPhoneNumber.getText();
        

        Client client = new Client(name, cpf, email, phoneNumber);
        App.clientRep.add(client);

        //System.out.println("Client was successfully added:\n" + client.toString());

        UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Client was successfully added to repository.",Alert.AlertType.INFORMATION);

        clearTextFields();

    }

    private void clearTextFields() {
        txtfName.setText("");
        txtfCPF.setText("");
        txtfEmail.setText("");
        txtfPhoneNumber.setText("");
    }

    @FXML
    private void switchToMainMenu() {
        try {
            App.setRoot("mainMenu");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    
}
