package Classes;

public class FornecedorObserver implements Observer {
    private String empresa;
    private int estoqueMinimo;
    private String ultimaNotificacao;

    public FornecedorObserver(String empresa, int estoqueMinimo) {
        this.empresa = empresa;
        this.estoqueMinimo = estoqueMinimo;
    }

    @Override
    public void update(String nomeProduto, int quantidade) {
        if (quantidade <= estoqueMinimo) {
            ultimaNotificacao = "[Fornecedor " + empresa + "] ALERTA: estoque crítico de '"
                    + nomeProduto + "'! Quantidade: " + quantidade
                    + ". Reposição necessária!";
        } else {
            ultimaNotificacao = "[Fornecedor " + empresa + "] Estoque de '"
                    + nomeProduto + "' em " + quantidade + " unidades. Nível normal.";
        }
        System.out.println(ultimaNotificacao);
    }

    public String getUltimaNotificacao() { return ultimaNotificacao; }
    public String getEmpresa()           { return empresa; }
}