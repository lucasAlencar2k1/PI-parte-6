package br.com.conexaoorm.p.i.tabelas;

import br.com.conexaoorm.p.i.servicos.ProdutoRepositorio;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ProdutoDAO implements ProdutoRepositorio {
    @Override
    public List<Produto> listarProdutos() {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            return manager.createQuery("SELECT DISTINCT p FROM Produto p LEFT JOIN FETCH p.fornecedores", Produto.class)
                    .getResultList();
        } finally {
            manager.close();
        }
    }

    @Override
    public void cadastrarProduto(Produto produto, Fornecedor fornecedorSelecionado) {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            manager.getTransaction().begin();
            if (fornecedorSelecionado != null) {
                Fornecedor fornecedor = manager.find(Fornecedor.class, fornecedorSelecionado.getId());
                if (fornecedor == null) {
                    throw new IllegalArgumentException("Fornecedor não encontrado!");
                }
                produto.getFornecedores().add(fornecedor);
                fornecedor.getProdutos().add(produto);
            }
            manager.persist(produto);
            manager.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            throw ex;
        } finally {
            manager.close();
        }
    }
}
