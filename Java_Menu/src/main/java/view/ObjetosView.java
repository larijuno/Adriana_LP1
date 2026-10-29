package view;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Tela dos objetos (parte 2). Uma janela por imagem: escolhe o objeto,
 * vê/altera os 3 atributos e clica nos 3 métodos.
 */
public class ObjetosView extends BaseView {

    private final ComboBox<String> cmbObjeto = new ComboBox<>();
    private final Label[] lblAtributos = new Label[3];
    private final TextField[] txtAtributos = new TextField[3];
    private final Button btnSalvar;
    private final Button[] btnMetodos = new Button[3];
    private final TextField[] txtParams = new TextField[3];
    private final TextArea txtSaida = new TextArea();

    public ObjetosView(String titulo, String[] objetos) {
        super(titulo);
        btnSalvar = botaoPrincipal("Salvar atributos");

        cmbObjeto.getItems().addAll(objetos);
        cmbObjeto.getSelectionModel().selectFirst();
        cmbObjeto.setPrefWidth(220);

        // Atributos
        GridPane atributos = novoFormulario();
        for (int i = 0; i < 3; i++) {
            lblAtributos[i] = new Label();
            txtAtributos[i] = new TextField();
            atributos.add(lblAtributos[i], 0, i);
            atributos.add(txtAtributos[i], 1, i);
        }

        // Métodos (cada um com um campo ao lado, para quando precisa de um valor)
        GridPane metodos = novoFormulario();
        for (int i = 0; i < 3; i++) {
            btnMetodos[i] = botaoPrincipal("Método");
            txtParams[i] = new TextField();
            metodos.add(btnMetodos[i], 0, i);
            metodos.add(txtParams[i], 1, i);
        }

        // Saída: o que os métodos escrevem
        txtSaida.setEditable(false);
        txtSaida.setPrefRowCount(14);
        txtSaida.setPrefWidth(400);
        txtSaida.getStyleClass().add("caixa");

        VBox direita = new VBox(14);
        direita.getChildren().addAll(lblResultado, new Label("O que o objeto respondeu:"), txtSaida);

        HBox conteudo = new HBox(18);
        conteudo.getChildren().addAll(
                cartao(new Label("Escolha o objeto:"), cmbObjeto,
                        new Label("Atributos"), atributos, btnSalvar,
                        new Label("Métodos"), metodos),
                direita);

        corpo.getChildren().add(conteudo);
    }

    // Troca os textos conforme o objeto escolhido (parametro null = método sem campo)
    public void setRotulos(String[] atributos, String[] metodos, String[] parametros) {
        for (int i = 0; i < 3; i++) {
            lblAtributos[i].setText(atributos[i] + ":");
            btnMetodos[i].setText(metodos[i]);
            txtParams[i].setPromptText(parametros[i]);
            boolean temCampo = parametros[i] != null;
            txtParams[i].setVisible(temCampo);
            txtParams[i].setManaged(temCampo);
        }
    }

    public void limparParametros() {
        for (TextField campo : txtParams) {
            campo.setText("");
        }
    }

    public void setAtributos(Object... valores) {
        for (int i = 0; i < 3; i++) {
            txtAtributos[i].setText(String.valueOf(valores[i]));
        }
    }

    public void adicionarSaida(String texto) {
        txtSaida.appendText(texto + "\n");
    }

    public ComboBox<String> getCmbObjeto() {
        return cmbObjeto;
    }

    public TextField[] getTxtAtributos() {
        return txtAtributos;
    }

    public Button getBtnSalvar() {
        return btnSalvar;
    }

    public Button[] getBtnMetodos() {
        return btnMetodos;
    }

    public TextField[] getTxtParams() {
        return txtParams;
    }
}
