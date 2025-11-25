package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.ProductoDTO;

import java.util.List;

public interface IProductoService {

    List<ProductoDTO> obtenerProductos();

    ProductoDTO guardarProducto(ProductoDTO productoDTO);

    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO);

    void eliminarProducto(Long id);

    ProductoDTO obtenerProductoPorId(Long id);
}
