package br.com.conexaoorm.p.i.senac;

import br.com.conexaoorm.p.i.servicos.*;
import br.com.conexaoorm.p.i.tabelas.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PISENAC {

    public static void main(String[] args) {
        RepositorioTeste repositorio = new RepositorioTeste();
        UsuarioService usuarios = new UsuarioService(repositorio);
        ProdutoService produtos = new ProdutoService(repositorio);
        FornecedorService fornecedores = new FornecedorService(repositorio);

        usuarios.cadastrarUsuario("Teste", "123", "teste@example.com", "Gerente");
        verificar(usuarios.listaUsuarios().size() == 1
                && usuarios.listaUsuarios().get(0).getRole().equals("Gerente"), "Cadastro e listagem de usuário");
        verificar(usuarios.validaUsuario("Teste", "123") != null, "Login válido");
        verificar(usuarios.validaUsuario("Teste", "errada") == null, "Login inválido");
        rejeitar(() -> usuarios.validaUsuario("", "123"), "Login com campo vazio");
        rejeitar(() -> usuarios.cadastrarUsuario("", "123", "teste@example.com", "Gerente"), "Usuário com campo vazio");
        verificar(usuarios.listaUsuarios().size() == 1, "Usuário inválido não cadastrado");

        fornecedores.cadastrarFornecedor("Empresa", "111", "empresa@example.com", "Rua A", "123", null);
        Fornecedor fornecedor = fornecedores.listaFornecedores().get(0);
        verificar(fornecedor.getNomeEmpresa().equals("Empresa") && fornecedor.getProdutos().isEmpty(),
                "Cadastro e listagem de fornecedor sem produto");
        rejeitar(() -> fornecedores.cadastrarFornecedor("", "111", "empresa@example.com", "Rua A", "123", null),
                "Fornecedor com campo vazio");
        verificar(fornecedores.listaFornecedores().size() == 1, "Fornecedor inválido não cadastrado");

        LocalDate data = LocalDate.of(2026, 5, 18);
        BigDecimal preco = new BigDecimal("20.00");
        produtos.cadastrarProduto("Produto", 5, preco, "Descrição", data, fornecedor);
        Produto produto = produtos.listarProdutos().get(0);
        verificar(produto.getNome().equals("Produto") && produto.getQuantidade() == 5
                && produto.getPreco().equals(preco) && produto.getDataDeCadastro().equals(data), "Cadastro e listagem de produto");
        verificar(repositorio.fornecedorRecebido == fornecedor, "Fornecedor selecionado enviado ao repositório de produto");
        fornecedores.cadastrarFornecedor("Empresa 2", "222", "empresa2@example.com", "Rua B", "456", produto);
        verificar(repositorio.produtoRecebido == produto && fornecedores.listaFornecedores().size() == 2,
                "Produto selecionado enviado ao repositório de fornecedor");
        produtos.cadastrarProduto("Sem vínculo", 1, preco, "Descrição", data, null);
        verificar(repositorio.fornecedorRecebido == null && produtos.listarProdutos().size() == 2,
                "Cadastro de produto sem fornecedor");
        rejeitar(() -> produtos.cadastrarProduto("", 5, preco, "Descrição", data, fornecedor), "Produto com campo vazio");
        rejeitar(() -> produtos.cadastrarProduto("Produto", 5, preco, "Descrição", null, fornecedor), "Produto sem data");
        verificar(produtos.listarProdutos().size() == 2, "Produto inválido não cadastrado");
        System.out.println("Todos os testes de serviço passaram.");
    }

    private static void verificar(boolean condicao, String teste) {
        if (!condicao) {
            throw new IllegalStateException("FALHOU: " + teste);
        }
        System.out.println("OK: " + teste);
    }

    private static void rejeitar(Runnable acao, String teste) {
        try {
            acao.run();
        } catch (IllegalArgumentException ex) {
            verificar(true, teste);
            return;
        }
        verificar(false, teste);
    }

    // Repositório em memória, utilizado exclusivamente pelos testes do main.
    private static class RepositorioTeste implements ProdutoRepositorio, FornecedorRepositorio, UsuarioRepositorio {
        private final List<Produto> produtos = new ArrayList<>();
        private final List<Fornecedor> fornecedores = new ArrayList<>();
        private final List<Usuario> usuarios = new ArrayList<>();
        private Fornecedor fornecedorRecebido;
        private Produto produtoRecebido;

        @Override public List<Produto> listarProdutos() { return produtos; }
        @Override public List<Fornecedor> listaFornecedores() { return fornecedores; }
        @Override public List<Usuario> listaUsuarios() { return usuarios; }
        @Override public void cadastrarProduto(Produto produto, Fornecedor fornecedor) {
            fornecedorRecebido = fornecedor;
            produtos.add(produto);
        }
        @Override public void cadastrarFornecedor(Fornecedor fornecedor, Produto produto) {
            produtoRecebido = produto;
            fornecedores.add(fornecedor);
        }
        @Override public void cadastrarUsuario(Usuario usuario) { usuarios.add(usuario); }
        @Override public Usuario validaUsuario(String nome, String senha) {
            return usuarios.stream().filter(u -> u.getNome().equals(nome) && u.getSenha().equals(senha))
                    .findFirst().orElse(null);
        }
    }
}
