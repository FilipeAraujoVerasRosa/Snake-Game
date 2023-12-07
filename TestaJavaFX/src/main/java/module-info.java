module com.example.testajavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.testajavafx to javafx.fxml;
    exports com.example.testajavafx;
}