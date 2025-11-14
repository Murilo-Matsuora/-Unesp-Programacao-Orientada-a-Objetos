module br.unesp.rc.librarysystem2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens br.unesp.rc.librarysystem2 to javafx.fxml;
    exports br.unesp.rc.librarysystem2;
}
