package br.com.conexaoorm.p.i.servicos;
import br.com.conexaoorm.p.i.tabelas.*;
import java.util.List;

public interface ProdutoRepositorio {
    List<Produto> listarProdutos();
    void cadastrarProduto(Produto produto, Fornecedor fornecedor);
}
