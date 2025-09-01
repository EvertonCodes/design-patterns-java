import factory.*;
import observer.*;
import singleton.Configuracao;

public class App {
    public static void main(String[] args) {

        // ---------------- FACTORY METHOD ----------------
        System.out.println("=== Factory Method ===");

        Notificador notificador = new NotificadorEmail();
        Notificacao n1 = notificador.criarNotificacao();
        n1.enviar("Mensagem de teste via Factory - EMAIL");

        notificador = new NotificadorSMS();
        Notificacao n2 = notificador.criarNotificacao();
        n2.enviar("Mensagem de teste via Factory - SMS");

        // ---------------- OBSERVER ----------------
        System.out.println("\n=== Observer ===");

        SistemaAlertas sistema = new SistemaAlertas();
        Usuario u1 = new Usuario("Alice");
        Usuario u2 = new Usuario("Bob");

        sistema.adicionarObservador(u1);
        sistema.adicionarObservador(u2);

        sistema.notificarTodos("Alerta crítico do sistema!");

        // ---------------- SINGLETON ----------------
        System.out.println("\n=== Singleton ===");

        Configuracao cfg1 = Configuracao.getInstancia();
        cfg1.setPropriedade("modo", "produção");

        Configuracao cfg2 = Configuracao.getInstancia();
        System.out.println("Modo atual: " + cfg2.getPropriedade("modo"));

        // Comprovando que cfg1 e cfg2 são a mesma instância
        System.out.println("cfg1 == cfg2 ? " + (cfg1 == cfg2));
    }
}
