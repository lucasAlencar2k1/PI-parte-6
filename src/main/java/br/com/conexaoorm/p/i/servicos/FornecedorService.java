package br.com.conexaoorm.p.i.servicos;

import br.com.conexaoorm.p.i.tabelas.Fornecedor;
import br.com.conexaoorm.p.i.tabelas.Produto;
import java.util.List;

public class FornecedorService {
    private final FornecedorRepositorio repositorio;

    public FornecedorService(FornecedorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Fornecedor> listaFornecedores() {
        return repositorio.listaFornecedores();
    }

    public void cadastrarFornecedor(String nomeEmpresa, String telefone, String email,
            String endereco, String cnpj, Produto produto) {
        if (vazio(nomeEmpresa) || vazio(telefone) || vazio(email) || vazio(endereco) || vazio(cnpj)) {
            throw new IllegalArgumentException("Todos os campos devem ser preenchidos!");
        }
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setNomeEmpresa(nomeEmpresa);
        fornecedor.setTelefone(telefone);
        fornecedor.setEmail(email);
        fornecedor.setEndereco(endereco);
        fornecedor.setCnpj(cnpj);
        repositorio.cadastrarFornecedor(fornecedor, produto);
    }

    private boolean vazio(String valor) {
        return valor == null || valor.isBlank();
    }
}
