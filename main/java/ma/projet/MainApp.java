package ma.projet;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        URL fxmlUrl = getClass().getResource("/ma/projet/view/Etudiant.fxml");
        System.out.println("FXML URL = " + fxmlUrl);

        if (fxmlUrl == null) {
            System.out.println("ERREUR : fichier FXML introuvable !");
            System.out.println("Verifie que le fichier est dans :");
            System.out.println("src/main/resources/ma/projet/view/Etudiant.fxml");
            return;
        }

        Parent root = FXMLLoader.load(fxmlUrl);
        primaryStage.setTitle("Gestion Etudiants");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}