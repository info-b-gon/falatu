package br.com.senai.infob.backend.falatu.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.falatu.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Usuario findByEmail(String email);
    
}