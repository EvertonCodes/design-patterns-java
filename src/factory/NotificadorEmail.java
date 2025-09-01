package factory;

public class NotificadorEmail extends Notificador {
    @Override
    public Notificacao criarNotificacao() {
        return new NotificacaoEmail();
    }
}