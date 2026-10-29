package model;

//A senha correta é 1234.
//Entrada: Senha digitada.
//Processamento: Comparar com a senha cadastrada.
//Saída: "Acesso permitido" ou "Acesso negado".

public class Login {

    private int senha;

    public Login() {
    }

    public Login(int senha) {
        this.senha = senha;
    }

    public boolean isAcessoPermitido() {
        return senha == 1234;
    }

    // Mesma lógica do exercício original; em vez de imprimir, devolve a mensagem
    public String login() {
        if (isAcessoPermitido()) {
            return "Acesso permitido";
        } else {
            return "Acesso negado";
        }
    }

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }
}
