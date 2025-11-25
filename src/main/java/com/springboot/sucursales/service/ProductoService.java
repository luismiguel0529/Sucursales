package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.ProductoDTO;
import com.springboot.sucursales.exception.NotFoundException;
import com.springboot.sucursales.mapper.Mapper;
import com.springboot.sucursales.model.Producto;
import com.springboot.sucursales.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<ProductoDTO> obtenerProductos() {
        return productoRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public ProductoDTO guardarProducto(ProductoDTO productoDTO) {
        Producto prod = Producto.builder()
                .nombre(productoDTO.getNombre())
                .categoria(productoDTO.getCategoria())
                .precio(productoDTO.getPrecio())
                .cantidad(productoDTO.getCantidad())
                .build();
        return Mapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setNombre(productoDTO.getNombre());
                    producto.setCategoria(productoDTO.getCategoria());
                    producto.setPrecio(productoDTO.getPrecio());
                    producto.setCantidad(productoDTO.getCantidad());
                    return productoRepository.save(producto);
                })
                .map(Mapper::toDTO)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado con id: " + id));
    }

    @Override
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    @Override
    public ProductoDTO obtenerProductoPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado con id: " + id));
        return Mapper.toDTO(producto);
    }
}
