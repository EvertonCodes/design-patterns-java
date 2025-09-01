package observer;

import java.util.ArrayList;
import java.util.List;

public class SistemaAlertas {
    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionarObservador(Usuario u) {
        usuarios.add(u);
    }

    public void notificarTodos(String mensagem) {
        for (Usuario u : usuarios) {
            u.receberAlerta(mensagem);
        }
    }
}