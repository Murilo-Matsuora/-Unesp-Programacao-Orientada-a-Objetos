/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.unesp.rc.librarysystem2.controller;

import br.unesp.rc.librarysystem2.App;
import br.unesp.rc.librarysystem2.model.Book;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author muril
 */
public class BookCreationScreenController {

    @FXML
    private TextField txtfTitle;
    @FXML
    private TextField txtfYearOfPublication;
    @FXML
    private TextField txtfAuthor;
    @FXML
    private TextField txtfAvailableCopies;
    @FXML
    private TextField txtfGenre;
    
    private Stage stage;
    
    @FXML
    private void onAddBookButtonClicked() throws IOException {
        if(txtfTitle.getText().equals("") || txtfYearOfPublication.getText().equals("") || txtfAuthor.getText().equals("") || txtfAvailableCopies.getText().equals("") || txtfGenre.getText().equals("") ){
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please complete all the fields.",Alert.AlertType.ERROR);
            return;
        }
        if(!txtfYearOfPublication.getText().matches("[0-9]+") || !txtfAvailableCopies.getText().matches("[0-9]+")){
            UnclosableAlert.showInformationDialog("Information Dialog", "Error!",
                "Please only use integers in Year of Publication and in Available Copies fields.",Alert.AlertType.ERROR);
            return;
        }

        String title = txtfTitle.getText();
        int publicationYear = Integer.parseInt(txtfYearOfPublication.getText());
        String author = txtfAuthor.getText();
        int availableCopies = Integer.parseInt(txtfAvailableCopies.getText());
        String genre = txtfGenre.getText();

        Book book = new Book(title, publicationYear, author, availableCopies, genre);
        App.bookRep.add(book);

        //System.out.println("Book was successfully added:\n" + book.toString());

        UnclosableAlert.showInformationDialog("Information Dialog", "Success!",
                "Book was successfully added to repository.",Alert.AlertType.INFORMATION);

        clearTextFields();

    }

    private void clearTextFields() {
        txtfTitle.setText("");
        txtfAuthor.setText("");
        txtfYearOfPublication.setText("");
        txtfAvailableCopies.setText("");
        txtfGenre.setText("");
    }

    @FXML
    private void switchToMainMenu() {
        try {
            App.setRoot("mainMenu");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }

}
