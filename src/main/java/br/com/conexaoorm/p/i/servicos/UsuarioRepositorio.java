package br.com.conexaoorm.p.i.servicos;
import br.com.conexaoorm.p.i.tabelas.*;
import java.util.List;

public interface UsuarioRepositorio {
    List<Usuario> listaUsuarios();
    Usuario validaUsuario(String nome, String senha);
    void cadastrarUsuario(Usuario usuario);
}
