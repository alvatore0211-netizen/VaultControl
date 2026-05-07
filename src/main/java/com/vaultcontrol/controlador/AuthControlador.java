package com.vaultcontrol.controlador;

import com.vaultcontrol.modelo.Usuario;
import com.vaultcontrol.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    // verifica en la base de datos
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        Usuario encontrado = usuarioRepositorio.findByUsernameAndPassword(
            usuario.getUsername(), usuario.getPassword()
        );

        if (encontrado != null) {
            respuesta.put("mensaje", "Autenticacion satisfactoria");
            respuesta.put("status", "ok");
        } else {
            respuesta.put("mensaje", "Error en la autenticacion");
            respuesta.put("status", "error");
        }

        return respuesta;
    }

    // guarda un nuevo usuario en la base de datos
    @PostMapping("/registro")
    public Map<String, String> registro(@RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();

        Usuario existente = usuarioRepositorio.findByUsername(usuario.getUsername());

        if (existente != null) {
            respuesta.put("mensaje", "El usuario ya existe");
            respuesta.put("status", "error");
        } else {
            usuarioRepositorio.save(usuario);
            respuesta.put("mensaje", "Usuario registrado correctamente");
            respuesta.put("status", "ok");
        }

        return respuesta;
    }

    // trae todos los usuarios
    @GetMapping("/usuarios")
    public List<Usuario> listar() {
        return usuarioRepositorio.findAll();
    }

    // actualiza un usuario
    @PutMapping("/usuarios/{id}")
    public Map<String, String> actualizar(@PathVariable int id, @RequestBody Usuario usuario) {
        Map<String, String> respuesta = new HashMap<>();
        usuario.setId(id);
        usuarioRepositorio.save(usuario);
        respuesta.put("status", "ok");
        respuesta.put("mensaje", "Usuario actualizado");
        return respuesta;
    }

    // elimina un usuario
    @DeleteMapping("/usuarios/{id}")
    public Map<String, String> eliminar(@PathVariable int id) {
        Map<String, String> respuesta = new HashMap<>();
        usuarioRepositorio.deleteById(id);
        respuesta.put("status", "ok");
        respuesta.put("mensaje", "Usuario eliminado");
        return respuesta;
    }
}