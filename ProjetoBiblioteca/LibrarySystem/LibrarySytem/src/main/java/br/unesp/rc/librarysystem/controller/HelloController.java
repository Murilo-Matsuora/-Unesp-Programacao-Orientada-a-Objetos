package br.unesp.rc.librarysystem.controller;

import br.unesp.rc.librarysystem.model.Book;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label welcomeText;
    private Book b1 = new Book("Quincas Borba",1978,"Machado de Assis",4,"Romance");

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Título: " + b1 + "\nAutor: " + b1);
        
    }
}
