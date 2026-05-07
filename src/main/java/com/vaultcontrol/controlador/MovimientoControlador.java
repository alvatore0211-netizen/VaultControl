package com.vaultcontrol.controlador;

import com.vaultcontrol.modelo.Movimiento;
import com.vaultcontrol.modelo.Producto;
import com.vaultcontrol.repositorio.MovimientoRepositorio;
import com.vaultcontrol.repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "*")
public class MovimientoControlador {

    @Autowired
    private MovimientoRepositorio movimientoRepositorio;

    @Autowired
    private ProductoRepositorio productoRepositorio;

    // trae todos los movimientos de un producto
    @GetMapping("/{productoId}")
    public List<Movimiento> obtener(@PathVariable int productoId) {
        return movimientoRepositorio.findByProductoId(productoId);
    }

    // registra un movimiento y actualiza la cantidad del producto
    @PostMapping
    public Map<String, String> registrar(@RequestBody Movimiento movimiento) {
        Producto producto = productoRepositorio.findById(movimiento.getProductoId()).orElse(null);

        if (producto == null) {
            return Map.of("status", "error", "mensaje", "Producto no encontrado");
        }

        int nuevaCantidad;
        if (movimiento.getTipo().equals("entrada")) {
            nuevaCantidad = producto.getCantidad() + movimiento.getCantidad();
        } else {
            nuevaCantidad = producto.getCantidad() - movimiento.getCantidad();
            if (nuevaCantidad < 0) {
                return Map.of("status", "error", "mensaje", "No hay suficiente stock");
            }
        }

        producto.setCantidad(nuevaCantidad);
        productoRepositorio.save(producto);
        movimientoRepositorio.save(movimiento);

        return Map.of("status", "ok", "mensaje", "Movimiento registrado");
    }
}