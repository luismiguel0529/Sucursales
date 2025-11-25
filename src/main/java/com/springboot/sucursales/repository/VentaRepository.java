package com.springboot.sucursales.repository;

import com.springboot.sucursales.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
