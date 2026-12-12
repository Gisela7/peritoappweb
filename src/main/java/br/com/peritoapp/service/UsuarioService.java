package br.com.peritoapp.service;

import br.com.peritoapp.model.Usuario;
import br.com.peritoapp.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
    
    public Usuario login(String email, String senha) {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        if (senha == null || senha.trim().isEmpty()) {
            return null;
        }

        Usuario usuario = usuarioRepository.findByEmail(email.trim())
                .orElse(null);

        if (usuario == null) {
            return null;
        }

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            return null;
        }

        return usuario;
    }

    public Usuario buscarPorEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        return usuarioRepository.findByEmail(email.trim())
                .orElse(null);
    }
    
    public Usuario salvar(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "Os dados do usuário não foram informados.");
        }

        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome do usuário é obrigatório.");
        }

        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O e-mail do usuário é obrigatório.");
        }

        if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A senha do usuário é obrigatória.");
        }

        if (usuario.getTipo() == null || usuario.getTipo().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O tipo do usuário é obrigatório.");
        }

        if (usuarioRepository.existsByEmail(usuario.getEmail().trim())) {
            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado.");
        }

        usuario.setNome(usuario.getNome().trim());
        usuario.setEmail(usuario.getEmail().trim());

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        return usuarioRepository.save(usuario);
    }
}
