package com.springboot.sucursales.repository;

import com.springboot.sucursales.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar primer producto por nombre
    Optional<Producto> findFirstByNombre(String nombre);
}
