package com.vaultcontrol.controlador;

import com.vaultcontrol.modelo.Usuario;
import com.vaultcontrol.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// Controlador para los endpoints de login y registro
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    //verifica en la base de datos
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        // Busca el usuario con esas la informacion
        Usuario encontrado = usuarioRepositorio.findByUsernameAndPassword(
            usuario.getUsername(), usuario.getPassword()
        );

        if (encontrado != null) {
            // Si existe, autenticacion correcta
            respuesta.put("mensaje", "Autenticacion satisfactoria");
            respuesta.put("status", "ok");
        } else {
            // Si no existe, error en la autenticacion
            respuesta.put("mensaje", "Error en la autenticacion");
            respuesta.put("status", "error");
        }

        return respuesta;
    }

    // guarda un nuevo usuario en la base de datos
    @PostMapping("/registro")
    public Map<String, String> registro(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        // Verifica si el usuario ya esta en uso
        Usuario existente = usuarioRepositorio.findByUsername(usuario.getUsername());

        if (existente != null) {
            respuesta.put("mensaje", "El usuario ya existe");
            respuesta.put("status", "error");
        } else {
            // Guarda el usuario
            usuarioRepositorio.save(usuario);
            respuesta.put("mensaje", "Usuario registrado correctamente");
            respuesta.put("status", "ok");
        }

        return respuesta;
    }
}