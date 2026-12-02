package br.com.senai.infob.backend.falatu.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.falatu.models.Usuario;
import br.com.senai.infob.backend.falatu.services.UsuarioService;


@RestController
@RequestMapping("/usuario")
public class UsuarioController {
  
  @Autowired 
  private UsuarioService usuarioService;

  @PostMapping("/cadastrar")
  public Usuario cadastrar(@RequestBody Usuario usuario) {
    return usuarioService.cadastrar(usuario);
  }

  @PostMapping("/logar")
  public String logar(@RequestBody Usuario usuario) {
    Usuario usuarioLogado = usuarioService.logar(usuario.getEmail(), usuario.getSenha());
    if (usuarioLogado != null) {
      return "Login bem-sucedido!";
    } else {
      return "Credenciais inválidas.";
    }
  }
}