package view;

import java.net.URL;

import javafx.scene.Scene;

/** Aplica o arquivo de estilo (cores) em uma janela. Se o arquivo não for encontrado, só não pinta. */
public final class Tema {

    private Tema() {
    }

    public static void aplicar(Scene cena) {
        URL css = Tema.class.getResource("/estilo.css");
        if (css != null) {
            cena.getStylesheets().add(css.toExternalForm());
        }
    }
}
