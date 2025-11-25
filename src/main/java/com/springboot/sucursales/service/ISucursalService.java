package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> obtenerSucursales();

    SucursalDTO obtenerSucursalPorId(Long id);

    SucursalDTO guardarSucursal(SucursalDTO sucursalDTO);

    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO);

    void eliminarSucursal(Long id);
}
