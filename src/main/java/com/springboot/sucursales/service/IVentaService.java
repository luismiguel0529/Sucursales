package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.VentaDTO;

import java.util.List;

public interface IVentaService {

    List<VentaDTO> obtenerVentas();

    VentaDTO obtenerVentaPorId(Long id);

    VentaDTO guardarVenta(VentaDTO ventaDTO);

    VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO);

    void eliminarVenta(Long id);
}
