package controller;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import model.Arara;
import model.Arvore;
import model.Bicicleta;
import model.Cabelo;
import model.Desenho;
import model.Estante;
import model.Estatua;
import model.Manequim;
import model.Mascara;
import model.Parede;
import model.Rosto;
import model.Trilha;
import view.ObjetosView;

/**
 * Controller da tela dos objetos (parte 2): usa as 12 classes do exercício das imagens.
 * As classes continuam iguais às entregues: os métodos delas escrevem com System.out.println,
 * então aqui a gente "captura" esse texto e mostra na tela.
 */
public class ObjetosController {

    // Os 12 objetos (criados uma vez só, valem para todas as janelas)
    private static final Manequim manequim = new Manequim("branco", "Zara", "Clássico");
    private static final Arara arara = new Arara(2, 1.5, "metal");
    private static final Estante estante = new Estante(1.8, 4, "prateleira solta");
    private static final Trilha trilha = new Trilha(2.5, 8.0, "não deixar lixo e respeitar a sinalização");
    private static final Bicicleta bicicleta = new Bicicleta("vermelha", 29, "Caloi");
    private static final Arvore arvore = new Arvore(30, 12.0, "Ipê-amarelo");
    private static final Mascara mascara = new Mascara("marrom", "Ritual", "Iorubá");
    private static final Parede parede = new Parede(2.7, "madeira", "rugosa");
    private static final Estatua estatua = new Estatua("Benin", 120, 45.5);
    private static final Cabelo cabelo = new Cabelo("preto", 30.0, "liso");
    private static final Rosto rosto = new Rosto("oval", "de frente", "sorrindo");
    private static final Desenho desenho = new Desenho("lisa", "papel", "mangá clássico");

    private final ObjetosView view;

    public ObjetosController(ObjetosView view) {
        this.view = view;
        view.getCmbObjeto().setOnAction(e -> trocarObjeto());
        view.getBtnSalvar().setOnAction(e -> salvar());
        for (int i = 0; i < 3; i++) {
            int numero = i;
            view.getBtnMetodos()[i].setOnAction(e -> executar(numero));
        }
        trocarObjeto();
    }

    // ---------- leitura dos campos da tela ----------
    private String objeto() {
        return view.getCmbObjeto().getValue();
    }

    private String texto(int i) {
        return view.getTxtAtributos()[i].getText().trim();
    }

    private int inteiro(int i) {
        return Integer.parseInt(texto(i));
    }

    private double decimal(int i) {
        return Double.parseDouble(texto(i).replace(',', '.'));
    }

    private String param(int i) {
        return view.getTxtParams()[i].getText().trim();
    }

    private int paramInt(int i) {
        return Integer.parseInt(param(i));
    }

    private double paramDec(int i) {
        return Double.parseDouble(param(i).replace(',', '.'));
    }

    // quando escolhe outro objeto: limpa os campos dos métodos e mostra os dados dele
    private void trocarObjeto() {
        view.limparParametros();
        carregar();
    }

    // mostra os rótulos e os valores atuais do objeto escolhido
    private void carregar() {
        switch (objeto()) {
            case "Manequim":
                view.setRotulos(new String[]{"Cor", "Marca", "Modelo"},
                        new String[]{"Escolher", "Comprar", "Posar"},
                        new String[]{"Novo modelo", null, "Pose"});
                view.setAtributos(manequim.getCor(), manequim.getMarca(), manequim.getModelo());
                break;
            case "Arara":
                view.setRotulos(new String[]{"Cabides", "Comprimento", "Material"},
                        new String[]{"Pendurar", "Organizar", "Limpar"},
                        new String[]{null, null, null});
                view.setAtributos(arara.getCabides(), arara.getComprimento(), arara.getMaterial());
                break;
            case "Estante":
                view.setRotulos(new String[]{"Tamanho", "Divisorias", "Danos"},
                        new String[]{"Ajustar", "Separar roupas", "Reparar"},
                        new String[]{"Novas divisorias", null, null});
                view.setAtributos(estante.getTamanho(), estante.getDivisorias(), estante.getDanos());
                break;
            case "Trilha":
                view.setRotulos(new String[]{"Largura", "Distancia", "Regras"},
                        new String[]{"Medir", "Andar", "Acampar"},
                        new String[]{null, "Km", null});
                view.setAtributos(trilha.getLargura(), trilha.getDistancia(), trilha.getRegras());
                break;
            case "Bicicleta":
                view.setRotulos(new String[]{"Cor", "Tamanho", "Marca"},
                        new String[]{"Pintar", "Personalizar", "Trocar"},
                        new String[]{"Nova cor", "Acessorio", "Peca"});
                view.setAtributos(bicicleta.getCor(), bicicleta.getTamanho(), bicicleta.getMarca());
                break;
            case "Arvore":
                view.setRotulos(new String[]{"Idade", "Altura", "Especie"},
                        new String[]{"Envelhecer", "Crescer", "Analisar"},
                        new String[]{null, null, null});
                view.setAtributos(arvore.getIdade(), arvore.getAltura(), arvore.getEspecie());
                break;
            case "Mascara":
                view.setRotulos(new String[]{"Cor", "Modelo", "Cultura"},
                        new String[]{"Personalizar", "Talhar", "Representar"},
                        new String[]{"Nova cor", null, null});
                view.setAtributos(mascara.getCor(), mascara.getModelo(), mascara.getCultura());
                break;
            case "Parede":
                view.setRotulos(new String[]{"Altura", "Material", "Textura"},
                        new String[]{"Definir", "Escolher", "Moldar"},
                        new String[]{"Nova altura", "Novo material", null});
                view.setAtributos(parede.getAltura(), parede.getMaterial(), parede.getTextura());
                break;
            case "Estatua":
                view.setRotulos(new String[]{"Origem", "Idade", "Peso"},
                        new String[]{"Exportar", "Analisar", "Pesar"},
                        new String[]{"Destino", null, null});
                view.setAtributos(estatua.getOrigem(), estatua.getIdade(), estatua.getPeso());
                break;
            case "Cabelo":
                view.setRotulos(new String[]{"Cor", "Tamanho", "Curvatura"},
                        new String[]{"Pintar", "Cortar", "Modelar"},
                        new String[]{"Nova cor", "Cm", "Nova curvatura"});
                view.setAtributos(cabelo.getCor(), cabelo.getTamanho(), cabelo.getCurvatura());
                break;
            case "Rosto":
                view.setRotulos(new String[]{"Formato", "Pose", "Expressao"},
                        new String[]{"Definir", "Posar", "Escolher"},
                        new String[]{"Novo formato", "Nova pose", "Nova expressao"});
                view.setAtributos(rosto.getFormato(), rosto.getPose(), rosto.getExpressao());
                break;
            case "Desenho":
                view.setRotulos(new String[]{"Textura", "Material", "Modelo"},
                        new String[]{"Aplicar", "Alternar", "Referenciar"},
                        new String[]{"Nova textura", "Novo material", null});
                view.setAtributos(desenho.getTextura(), desenho.getMaterial(), desenho.getModelo());
                break;
        }
    }

    // ---------- botão "Salvar atributos" (usa os setters) ----------
    private void salvar() {
        try {
            switch (objeto()) {
                case "Manequim":
                    manequim.setCor(texto(0));
                    manequim.setMarca(texto(1));
                    manequim.setModelo(texto(2));
                    break;
                case "Arara":
                    arara.setCabides(inteiro(0));
                    arara.setComprimento(decimal(1));
                    arara.setMaterial(texto(2));
                    break;
                case "Estante":
                    estante.setTamanho(decimal(0));
                    estante.setDivisorias(inteiro(1));
                    estante.setDanos(texto(2));
                    break;
                case "Trilha":
                    trilha.setLargura(decimal(0));
                    trilha.setDistancia(decimal(1));
                    trilha.setRegras(texto(2));
                    break;
                case "Bicicleta":
                    bicicleta.setCor(texto(0));
                    bicicleta.setTamanho(inteiro(1));
                    bicicleta.setMarca(texto(2));
                    break;
                case "Arvore":
                    arvore.setIdade(inteiro(0));
                    arvore.setAltura(decimal(1));
                    arvore.setEspecie(texto(2));
                    break;
                case "Mascara":
                    mascara.setCor(texto(0));
                    mascara.setModelo(texto(1));
                    mascara.setCultura(texto(2));
                    break;
                case "Parede":
                    parede.setAltura(decimal(0));
                    parede.setMaterial(texto(1));
                    parede.setTextura(texto(2));
                    break;
                case "Estatua":
                    estatua.setOrigem(texto(0));
                    estatua.setIdade(inteiro(1));
                    estatua.setPeso(decimal(2));
                    break;
                case "Cabelo":
                    cabelo.setCor(texto(0));
                    cabelo.setTamanho(decimal(1));
                    cabelo.setCurvatura(texto(2));
                    break;
                case "Rosto":
                    rosto.setFormato(texto(0));
                    rosto.setPose(texto(1));
                    rosto.setExpressao(texto(2));
                    break;
                case "Desenho":
                    desenho.setTextura(texto(0));
                    desenho.setMaterial(texto(1));
                    desenho.setModelo(texto(2));
                    break;
            }
            view.setSucesso("Atributos salvos!");
        } catch (NumberFormatException ex) {
            view.setErro("Digite números válidos nos campos numéricos.");
        }
    }

    // ---------- botões dos métodos ----------
    private void executar(int numero) {
        // se o método precisa de um valor, o campo ao lado do botão não pode ficar vazio
        if (view.getTxtParams()[numero].isVisible() && param(numero).isEmpty()) {
            view.setErro("Preencha o campo ao lado do botão.");
            return;
        }
        try {
            String saida = capturar(() -> chamar(numero));
            view.adicionarSaida(saida);
            view.setResultado("Método executado!");
            carregar(); // alguns métodos mudam os atributos, então atualiza os campos
        } catch (NumberFormatException ex) {
            view.setErro("Digite um número válido ao lado do botão.");
        }
    }

    private void chamar(int numero) {
        switch (objeto()) {
            case "Manequim":
                if (numero == 0) {
                    manequim.escolher(param(0));
                } else if (numero == 1) {
                    manequim.comprar();
                } else {
                    manequim.posar(param(2));
                }
                break;
            case "Arara":
                if (numero == 0) {
                    arara.pendurar();
                } else if (numero == 1) {
                    arara.organizar();
                } else {
                    arara.limpar();
                }
                break;
            case "Estante":
                if (numero == 0) {
                    estante.ajustar(paramInt(0));
                } else if (numero == 1) {
                    estante.separarRoupas();
                } else {
                    estante.reparar();
                }
                break;
            case "Trilha":
                if (numero == 0) {
                    trilha.medir();
                } else if (numero == 1) {
                    trilha.andar(paramDec(1));
                } else {
                    trilha.acampar();
                }
                break;
            case "Bicicleta":
                if (numero == 0) {
                    bicicleta.pintar(param(0));
                } else if (numero == 1) {
                    bicicleta.personalizar(param(1));
                } else {
                    bicicleta.trocar(param(2));
                }
                break;
            case "Arvore":
                if (numero == 0) {
                    arvore.envelhecer();
                } else if (numero == 1) {
                    arvore.crescer();
                } else {
                    arvore.analisar();
                }
                break;
            case "Mascara":
                if (numero == 0) {
                    mascara.personalizar(param(0));
                } else if (numero == 1) {
                    mascara.talhar();
                } else {
                    mascara.representar();
                }
                break;
            case "Parede":
                if (numero == 0) {
                    parede.definir(paramDec(0));
                } else if (numero == 1) {
                    parede.escolher(param(1));
                } else {
                    parede.moldar();
                }
                break;
            case "Estatua":
                if (numero == 0) {
                    estatua.exportar(param(0));
                } else if (numero == 1) {
                    estatua.analisar();
                } else {
                    estatua.pesar();
                }
                break;
            case "Cabelo":
                if (numero == 0) {
                    cabelo.pintar(param(0));
                } else if (numero == 1) {
                    cabelo.cortar(paramDec(1));
                } else {
                    cabelo.modelar(param(2));
                }
                break;
            case "Rosto":
                if (numero == 0) {
                    rosto.definir(param(0));
                } else if (numero == 1) {
                    rosto.posar(param(1));
                } else {
                    rosto.escolher(param(2));
                }
                break;
            case "Desenho":
                if (numero == 0) {
                    desenho.aplicar(param(0));
                } else if (numero == 1) {
                    desenho.alternar(param(1));
                } else {
                    desenho.referenciar();
                }
                break;
        }
    }

    // Pega o que os métodos escrevem com System.out.println e devolve como texto
    private String capturar(Runnable acao) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            acao.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8).trim();
    }
}
