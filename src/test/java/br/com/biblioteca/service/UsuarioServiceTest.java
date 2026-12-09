package br.com.biblioteca.service;

import br.com.biblioteca.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioServiceTest {
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService();
    }

    @Test
    void deveCadastrarUsuarioValido() {
        Usuario usuario = usuarioService.cadastrar(
                "Carlos Silva", "Rua das Flores, 123", "carlos@email.com"
        );

        assertNotNull(usuario);
        assertEquals("Carlos Silva", usuario.getNome());
        assertEquals("Rua das Flores, 123", usuario.getEndereco());
        assertEquals("carlos@email.com", usuario.getEmail());
        assertEquals(1, usuarioService.listarUsuarios().size());
    }

    @Test
    void naoDeveCadastrarEmailInvalido() {
        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar(
                        "Carlos Silva", "Rua das Flores, 123", "carlos-email.com"
                )
        );
        assertTrue(usuarioService.listarUsuarios().isEmpty());
    }

    @Test
    void naoDeveCadastrarEmailDuplicado() {
        usuarioService.cadastrar(
                "Carlos Silva", "Rua das Flores, 123", "carlos@email.com"
        );

        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar(
                        "Maria Silva", "Rua Central, 456", "CARLOS@email.com"
                )
        );
        assertEquals(1, usuarioService.listarUsuarios().size());
    }

    @Test
    void naoDeveCadastrarUsuarioComCamposVazios() {
        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar("", "", "")
        );
        assertTrue(usuarioService.listarUsuarios().isEmpty());
    }

    @Test
    void naoDeveCadastrarUsuarioComNomeNulo() {
        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar(null, "Rua Central, 456", "ana@email.com")
        );
    }

    @Test
    void naoDeveCadastrarUsuarioComEnderecoNulo() {
        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar("Ana Silva", null, "ana@email.com")
        );
    }

    @Test
    void naoDeveCadastrarUsuarioComEmailNulo() {
        assertThrows(IllegalArgumentException.class, () ->
                usuarioService.cadastrar("Ana Silva", "Rua Central, 456", null)
        );
    }
}
