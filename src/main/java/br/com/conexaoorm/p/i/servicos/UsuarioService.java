package br.com.conexaoorm.p.i.servicos;

import br.com.conexaoorm.p.i.tabelas.Usuario;
import java.util.List;

public class UsuarioService {
    private final UsuarioRepositorio repositorio;

    public UsuarioService(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Usuario> listaUsuarios() {
        return repositorio.listaUsuarios();
    }

    public Usuario validaUsuario(String nome, String senha) {
        if (vazio(nome) || vazio(senha)) {
            throw new IllegalArgumentException("Informe nome e senha!");
        }
        return repositorio.validaUsuario(nome, senha);
    }

    public void cadastrarUsuario(String nome, String senha, String email, String role) {
        if (vazio(nome) || vazio(senha) || vazio(email) || vazio(role)) {
            throw new IllegalArgumentException("Todos os campos devem ser preenchidos!");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setSenha(senha);
        usuario.setEmail(email);
        usuario.setRole(role);
        repositorio.cadastrarUsuario(usuario);
    }

    private boolean vazio(String valor) {
        return valor == null || valor.isBlank();
    }
}
