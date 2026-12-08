package br.com.conexaoorm.p.i.tabelas;

import br.com.conexaoorm.p.i.servicos.UsuarioRepositorio;
import jakarta.persistence.EntityManager;
import java.util.List;

public class UsuarioDAO implements UsuarioRepositorio {
    @Override
    public Usuario validaUsuario(String nome, String senha) {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            List<Usuario> usuarios = manager.createQuery(
                    "SELECT u FROM Usuario u WHERE u.nome = :nome AND u.senha = :senha", Usuario.class)
                    .setParameter("nome", nome)
                    .setParameter("senha", senha)
                    .setMaxResults(1).getResultList();
            return usuarios.isEmpty() ? null : usuarios.get(0);
        } finally {
            manager.close();
        }
    }

    @Override
    public List<Usuario> listaUsuarios() {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            return manager.createQuery("SELECT u FROM Usuario u", Usuario.class).getResultList();
        } finally {
            manager.close();
        }
    }

    @Override
    public void cadastrarUsuario(Usuario usuario) {
        EntityManager manager = JPAutil.getEntityManager();
        try {
            manager.getTransaction().begin();
            manager.persist(usuario);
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
