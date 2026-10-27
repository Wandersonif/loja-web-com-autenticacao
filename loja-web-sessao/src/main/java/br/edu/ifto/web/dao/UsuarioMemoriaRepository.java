package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;
import java.util.HashMap;
import java.util.Map;

public class UsuarioMemoriaRepository {
    private final Map<String, Usuario> usuarios = new HashMap<>();
    private final Map<String, String> senhas = new HashMap<>();

    public UsuarioMemoriaRepository() {
        cadastrar("Carlos Lima", "carlos@loja.com", "123456");
        cadastrar("Ana Beatriz Santos", "ana@loja.com", "123456");
    }

    private void cadastrar(String nome, String email, String senha) {
        usuarios.put(email, new Usuario(nome, email));
        senhas.put(email, senha);
    }

    public Usuario autenticar(String email, String senha) {
        if (email == null || senha == null) {
            return null;
        }

        String emailInformado = email.trim().toLowerCase(java.util.Locale.ROOT);
        Usuario usuario = usuarios.get(emailInformado);
        if (usuario != null && senha.equals(senhas.get(emailInformado))) {
            return usuario;
        }
        return null;
    }
}
