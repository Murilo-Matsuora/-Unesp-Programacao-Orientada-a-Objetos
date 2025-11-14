package br.unesp.rc.librarysystem2;

import br.unesp.rc.librarysystem2.repository.BookRepository;
import br.unesp.rc.librarysystem2.repository.ClientRepository;
import br.unesp.rc.librarysystem2.repository.TransactionRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    
    public static BookRepository bookRep = new BookRepository();
    public static ClientRepository clientRep = new ClientRepository();
    public static TransactionRepository transactionRep = new TransactionRepository();
    

    @Override
    public void start(Stage stage) throws IOException {
        
        //Main.initializeDefaultData(clientRep, bookRep, transactionRep);
        
        scene = new Scene(loadFXML("mainMenu"), 640, 480);
        stage.setTitle("Library Service");
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}