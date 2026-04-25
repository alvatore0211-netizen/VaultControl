package com.vaultcontrol.repositorio;

import com.vaultcontrol.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring genera automaticamente los metodos para acceder a la BD
public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {
}