package Classes;

public class GerenteObserver implements Observer {
    private String nome;
    private String ultimaNotificacao;

    public GerenteObserver(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(String nomeProduto, int quantidade) {
        ultimaNotificacao = "[Gerente " + nome + "] Produto '" + nomeProduto
                + "' atualizado. Quantidade atual: " + quantidade + ".";
        System.out.println(ultimaNotificacao);
    }

    public String getUltimaNotificacao() { return ultimaNotificacao; }
    public String getNome()              { return nome; }
}