package com.vaultcontrol.repositorio;

import com.vaultcontrol.modelo.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovimientoRepositorio extends JpaRepository<Movimiento, Integer> {
    // trae todos los movimientos de un producto
    List<Movimiento> findByProductoId(int productoId);
}