package br.com.conexaoorm.p.i.servicos;
import br.com.conexaoorm.p.i.tabelas.*;
import java.util.List;

public interface FornecedorRepositorio {
    List<Fornecedor> listaFornecedores();
    void cadastrarFornecedor(Fornecedor fornecedor, Produto produto);
}
