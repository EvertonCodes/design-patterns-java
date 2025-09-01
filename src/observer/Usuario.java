package observer;

public class Usuario {
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void receberAlerta(String mensagem) {
        System.out.println(nome + " recebeu alerta: " + mensagem);
    }
}