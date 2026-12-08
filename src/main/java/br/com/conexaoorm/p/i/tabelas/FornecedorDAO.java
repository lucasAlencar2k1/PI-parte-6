package br.com.conexaoorm.p.i.tabelas;

import br.com.conexaoorm.p.i.servicos.FornecedorRepositorio;
import jakarta.persistence.EntityManager;
import java.util.List;

public class FornecedorDAO implements FornecedorRepositorio {
    @Override
    public List<Fornecedor> listaFornecedores() {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            return manager.createQuery("SELECT f FROM Fornecedor f", Fornecedor.class).getResultList();
        } finally {
            manager.close();
        }
    }

    @Override
    public void cadastrarFornecedor(Fornecedor fornecedor, Produto produtoSelecionado) {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            manager.getTransaction().begin();
            manager.persist(fornecedor);
            if (produtoSelecionado != null) {
                Produto produto = manager.find(Produto.class, produtoSelecionado.getId());
                if (produto == null) {
                    throw new IllegalArgumentException("Produto não encontrado!");
                }
                fornecedor.getProdutos().add(produto);
                produto.getFornecedores().add(fornecedor);
            }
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

    public Fornecedor buscarFornecedorPorId(int id) {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            return manager.find(Fornecedor.class, id);
        } finally {
            manager.close();
        }
    }
}
