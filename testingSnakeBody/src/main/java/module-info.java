module com.example.testingsnakebody {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.testingsnakebody to javafx.fxml;
    exports com.example.testingsnakebody;
}