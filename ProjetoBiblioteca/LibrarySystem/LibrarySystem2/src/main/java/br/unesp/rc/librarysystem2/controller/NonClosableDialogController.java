/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class NonClosableDialogController {

    private static Stage dialogStage = new Stage();
    private static boolean isVisible = false;
    
    @FXML
    public static void handleClose() {
        dialogStage.close();
        dialogStage.hide();
    }
    
    
    public static void openNonClosableWindow(Class<?> controllerClass, String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(controllerClass.getResource("/br/unesp/rc/librarysystem2/"+fxmlFile));
            Parent root = loader.load();

            if(!isVisible){
                dialogStage.initModality(Modality.APPLICATION_MODAL); 
            }
            dialogStage.setTitle(title); 
            dialogStage.setScene(new Scene(root,600,400));
            dialogStage.showAndWait();
            isVisible = true;
            
            } catch (Exception ex) {
                ex.printStackTrace();
        }
    }
}
