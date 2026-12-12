package br.com.peritoapp.controller;

import br.com.peritoapp.model.Usuario;
import br.com.peritoapp.service.UsuarioService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@RequestBody Usuario usuario) {
        try {
            Usuario novoUsuario = usuarioService.salvar(usuario);
            return ResponseEntity.ok(
                    criarResposta(novoUsuario)
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario dados) {

        Usuario usuario = usuarioService.login(
                dados.getEmail(),
                dados.getSenha()
        );

        if (usuario == null) {
            return ResponseEntity.status(401)
                    .body("E-mail ou senha inválidos.");
        }

        return ResponseEntity.ok(criarResposta(usuario));
    }

    private Map<String, Object> criarResposta(Usuario usuario) {
        return Map.of(
                "id", usuario.getId(),
                "nome", usuario.getNome(),
                "email", usuario.getEmail(),
                "tipo", usuario.getTipo()
        );
    }
}