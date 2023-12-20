module com.example.killme {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.killme to javafx.fxml;
    exports com.example.killme;
}