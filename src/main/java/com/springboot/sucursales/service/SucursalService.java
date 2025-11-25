package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.SucursalDTO;
import com.springboot.sucursales.exception.NotFoundException;
import com.springboot.sucursales.mapper.Mapper;
import com.springboot.sucursales.model.Sucursal;
import com.springboot.sucursales.repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<SucursalDTO> obtenerSucursales() {
        return sucursalRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public SucursalDTO obtenerSucursalPorId(Long id) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada con id: " + id));
        return Mapper.toDTO(sucursal);
    }

    @Override
    public SucursalDTO guardarSucursal(SucursalDTO sucursalDTO) {

        Sucursal sucursal = Sucursal.builder()
                .nombre(sucursalDTO.getNombre())
                .direccion(sucursalDTO.getDireccion())
                .build();
        return Mapper.toDTO(sucursalRepository.save(sucursal));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {
        return sucursalRepository.findById(id)
                .map(sucursal -> {
                    sucursal.setNombre(sucursalDTO.getNombre());
                    sucursal.setDireccion(sucursalDTO.getDireccion());
                    return sucursalRepository.save(sucursal);
                })
                .map(Mapper::toDTO)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada con id: " + id));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!sucursalRepository.existsById(id)) {
            throw new NotFoundException("Sucursal no encontrada con id: " + id);
        }
        sucursalRepository.deleteById(id);
    }
}
