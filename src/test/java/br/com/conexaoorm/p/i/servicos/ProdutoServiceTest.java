package br.com.conexaoorm.p.i.servicos;

import br.com.conexaoorm.p.i.tabelas.Fornecedor;
import br.com.conexaoorm.p.i.tabelas.Produto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdutoServiceTest {
    private final RepositorioTeste repositorio = new RepositorioTeste();
    private final ProdutoService service = new ProdutoService(repositorio);
    private final BigDecimal preco = new BigDecimal("20.00");
    private final LocalDate data = LocalDate.of(2026, 5, 18);

    @Test
    void cadastrarProdutoValido() {
        service.cadastrarProduto("Produto teste", 5, preco, "Teste", data, null);

        assertEquals(1, service.listarProdutos().size());
        Produto produto = service.listarProdutos().get(0);
        assertEquals("Produto teste", produto.getNome());
        assertEquals(5, produto.getQuantidade());
        assertEquals(preco, produto.getPreco());
        assertEquals("Teste", produto.getDescricao());
        assertEquals(data, produto.getDataDeCadastro());
    }

    @Test
    void naoCadastrarProdutoSemNome() {
        assertThrows(IllegalArgumentException.class, () ->
                service.cadastrarProduto("", 5, preco, "Teste", data, null));
        assertTrue(service.listarProdutos().isEmpty());
    }

    @Test
    void naoCadastrarProdutoSemData() {
        assertThrows(IllegalArgumentException.class, () ->
                service.cadastrarProduto("Produto teste", 5, preco, "Teste", null, null));
        assertTrue(service.listarProdutos().isEmpty());
    }

    // Repositório em memória para testar sem acessar o banco.
    private static class RepositorioTeste implements ProdutoRepositorio {
        private final List<Produto> produtos = new ArrayList<>();

        @Override
        public List<Produto> listarProdutos() {
            return produtos;
        }

        @Override
        public void cadastrarProduto(Produto produto, Fornecedor fornecedor) {
            produtos.add(produto);
        }
    }
}
