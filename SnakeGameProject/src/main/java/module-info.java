module miniproject.snakegame {
    requires javafx.controls;
    requires javafx.fxml;


    opens miniproject.snakegame to javafx.fxml;
    exports miniproject.snakegame;
}