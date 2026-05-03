package Classes;

import java.util.ArrayList;
import java.util.List;

public class RelatorioEstoque implements Observer {
    private List<String> historico = new ArrayList<>();
    private String ultimaNotificacao;

    @Override
    public void update(String nomeProduto, int quantidade) {
        ultimaNotificacao = "[Relatório] Registrado: '" + nomeProduto
                + "' → " + quantidade + " unidades.";
        historico.add(ultimaNotificacao);
        System.out.println(ultimaNotificacao);
    }

    public String getUltimaNotificacao() { return ultimaNotificacao; }
    public List<String> getHistorico()   { return historico; }
}