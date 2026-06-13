package busisness;

//archivo: Main.java (en el paquete gui o en raíz)
import javafx.application.Application;
import javafx.stage.Stage;
import gui.GUI;

public class Main extends Application {

 @Override
 public void start(Stage primaryStage) {
     GUI gui = new GUI();
     gui.start(primaryStage); // ahora sí se llama correctamente
 }

 public static void main(String[] args) {
     launch(args);
 }
}