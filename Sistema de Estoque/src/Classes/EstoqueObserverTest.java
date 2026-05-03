package Classes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstoqueObserverTest {

    private Produto criarProduto() {
        return new Produto("Café 500g", 50);
    }

    @Test
    void gerenteDeveSerNotificadoAoAtualizarQuantidade() {
        Produto produto = criarProduto();
        GerenteObserver gerente = new GerenteObserver("Carlos");
        produto.adicionarObserver(gerente);

        produto.atualizarQuantidade(30);

        assertNotNull(gerente.getUltimaNotificacao());
        assertTrue(gerente.getUltimaNotificacao().contains("30"));
    }

    @Test
    void fornecedorDeveReceberAlertaQuandoEstoqueCritico() {
        Produto produto = criarProduto();
        FornecedorObserver fornecedor = new FornecedorObserver("CaféBras", 10);
        produto.adicionarObserver(fornecedor);

        produto.atualizarQuantidade(8);

        assertTrue(fornecedor.getUltimaNotificacao().contains("crítico"));
    }

    @Test
    void fornecedorNaoDeveAlertarComEstoqueNormal() {
        Produto produto = criarProduto();
        FornecedorObserver fornecedor = new FornecedorObserver("CaféBras", 10);
        produto.adicionarObserver(fornecedor);

        produto.atualizarQuantidade(30);

        assertTrue(fornecedor.getUltimaNotificacao().contains("normal"));
    }

    @Test
    void relatorioDeveRegistrarHistorico() {
        Produto produto = criarProduto();
        RelatorioEstoque relatorio = new RelatorioEstoque();
        produto.adicionarObserver(relatorio);

        produto.atualizarQuantidade(30);
        produto.atualizarQuantidade(8);
        produto.atualizarQuantidade(100);

        assertEquals(3, relatorio.getHistorico().size());
    }

    @Test
    void todosObserversDevemSerNotificados() {
        Produto produto = criarProduto();
        GerenteObserver gerente = new GerenteObserver("Carlos");
        FornecedorObserver fornecedor = new FornecedorObserver("CaféBras", 10);
        RelatorioEstoque relatorio = new RelatorioEstoque();

        produto.adicionarObserver(gerente);
        produto.adicionarObserver(fornecedor);
        produto.adicionarObserver(relatorio);

        produto.atualizarQuantidade(20);

        assertNotNull(gerente.getUltimaNotificacao());
        assertNotNull(fornecedor.getUltimaNotificacao());
        assertNotNull(relatorio.getUltimaNotificacao());
    }

    @Test
    void observerRemovidoNaoDeveSerNotificado() {
        Produto produto = criarProduto();
        FornecedorObserver fornecedor = new FornecedorObserver("CaféBras", 10);
        produto.adicionarObserver(fornecedor);

        produto.removerObserver(fornecedor);
        produto.atualizarQuantidade(5);

        assertNull(fornecedor.getUltimaNotificacao());
    }

    @Test
    void quantidadeDeveSerAtualizadaCorretamente() {
        Produto produto = criarProduto();
        produto.atualizarQuantidade(75);
        assertEquals(75, produto.getQuantidade());
    }
}