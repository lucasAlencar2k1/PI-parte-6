package br.com.conexaoorm.p.i.servicos;

import br.com.conexaoorm.p.i.tabelas.Produto;
import br.com.conexaoorm.p.i.tabelas.Fornecedor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ProdutoService {
    private final ProdutoRepositorio repositorio;

    public ProdutoService(ProdutoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Produto> listarProdutos() {
        return repositorio.listarProdutos();
    }

    public void cadastrarProduto(String nome, int quantidade, BigDecimal preco,
            String descricao, LocalDate dataDeCadastro, Fornecedor fornecedor) {
        if (nome == null || nome.isBlank() || descricao == null || descricao.isBlank()
                || preco == null || dataDeCadastro == null) {
            throw new IllegalArgumentException("Preencha todos os campos!");
        }
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setQuantidade(quantidade);
        produto.setPreco(preco);
        produto.setDescricao(descricao);
        produto.setDataDeCadastro(dataDeCadastro);
        repositorio.cadastrarProduto(produto, fornecedor);
    }
}
