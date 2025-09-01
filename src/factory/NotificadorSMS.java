package factory;

public class NotificadorSMS extends Notificador {
    @Override
    public Notificacao criarNotificacao() {
        return new NotificacaoSMS();
    }
}