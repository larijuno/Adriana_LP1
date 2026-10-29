package application;

import controller.MenuController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.MenuView;
import view.Tema;

/** Classe principal: monta o menu (View + Controller) e abre a janela. */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        MenuView view = new MenuView();
        new MenuController(view);

        Scene cena = new Scene(view.getRoot());
        Tema.aplicar(cena);

        stage.setTitle("Exercícios Java");
        stage.setScene(cena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
