package com.vaultcontrol.repositorio;

import com.vaultcontrol.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    // Busca un usuario por su username y passwod
    Usuario findByUsernameAndPassword(String username, String password);

    Usuario findByUsername(String username);
}