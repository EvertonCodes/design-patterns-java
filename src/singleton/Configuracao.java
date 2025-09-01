package singleton;

import java.util.HashMap;
import java.util.Map;

public class Configuracao {
    private static Configuracao instancia;
    private Map<String, String> propriedades = new HashMap<>();

    private Configuracao() {}

    public static Configuracao getInstancia() {
        if (instancia == null) {
            instancia = new Configuracao();
        }
        return instancia;
    }

    public void setPropriedade(String chave, String valor) {
        propriedades.put(chave, valor);
    }

    public String getPropriedade(String chave) {
        return propriedades.get(chave);
    }
}