package javafxwork;
import javafx.application.Application;


// The launcher class is necessary for the Jar file.
// This will be important in case we want/need to create an executable file
public class Launcher {
    public static void main(String[]args) {
        Application.launch(StartScreen.class,args);
    }


}
