package com.vaultcontrol.controlador;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.vaultcontrol.modelo.Producto;
import com.vaultcontrol.repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

// Controlador que maneja las peticiones web
@Controller
public class ProductoControlador {

    // Spring inyecta automaticamente el repositorio
    @Autowired
    private ProductoRepositorio repositorio;

    // Muestra la lista de productos en la vista Thymeleaf
    @GetMapping("/productos")
    public String listar(Model model) {
        List<Producto> lista = repositorio.findAll();
        model.addAttribute("productos", lista);
        return "index";
    }

    // Agrega un nuevo producto desde el formulario Thymeleaf
    @PostMapping("/agregar")
    public String agregar(@RequestParam String nombre,
                          @RequestParam int cantidad,
                          @RequestParam double precio) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCantidad(cantidad);
        p.setPrecio(precio);
        repositorio.save(p);
        return "redirect:/productos";
    }

    // Elimina un producto desde el formulario Thymeleaf
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam int id) {
        repositorio.deleteById(id);
        return "redirect:/productos";
    }

    // Endpoint REST para que React obtenga la lista de productos
    @GetMapping("/productos/api")
    @ResponseBody
    public List<Producto> listarApi() {
        return repositorio.findAll();
    }

    // Endpoint REST para que React agregue un producto
    @PostMapping("/productos/api")
    @ResponseBody
    public Producto agregarApi(@RequestBody Producto p) {
        return repositorio.save(p);
    }

    // Endpoint REST para que React elimine un producto
    @DeleteMapping("/productos/api/{id}")
    @ResponseBody
    public void eliminarApi(@PathVariable int id) {
        repositorio.deleteById(id);
    }
    // Endpoint para actualizar un producto
@PutMapping("/productos/api/{id}")
@ResponseBody
public Producto actualizarApi(@PathVariable int id, @RequestBody Producto p) {
    p.setId(id);
    return repositorio.save(p);
}


}