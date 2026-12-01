package br.com.senai.infob.backend.falatu.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.falatu.models.Usuario;
import br.com.senai.infob.backend.falatu.repositories.UsuarioRepository;

@Service
public class UsuarioService {
  
  @Autowired
  private UsuarioRepository usuarioRepository;

  public Usuario cadastrar(Usuario usuario) {
    return usuarioRepository.save(usuario);
  }

  public Usuario logar(String email, String senha) {
    Usuario usuario = usuarioRepository.findByEmail(email);
    if (usuario != null && usuario.getSenha().equals(senha)) {
      return usuario;
    }
    return null;
  }
}