package br.com.biblioteca.service;

import br.com.biblioteca.model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();

    public Usuario cadastrar(String nome, String endereco, String email) {
        validarCampos(nome, endereco, email);
        validarEmail(email);
        verificarEmailDuplicado(email);

        Usuario usuario = new Usuario(
                nome.trim(), endereco.trim(), email.trim()
        );
        usuarios.add(usuario);
        return usuario;
    }

    private void validarCampos(String nome, String endereco, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço obrigatório.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("E-mail obrigatório.");
        }
    }

    private void validarEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.trim().matches(regex)) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
    }

    private void verificarEmailDuplicado(String email) {
        boolean existe = usuarios.stream()
                .anyMatch(usuario ->
                        usuario.getEmail().equalsIgnoreCase(email.trim())
                );

        if (existe) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }
}
