package com.springboot.sucursales.mapper;

import com.springboot.sucursales.dto.DetalleVentaDTO;
import com.springboot.sucursales.dto.ProductoDTO;
import com.springboot.sucursales.dto.SucursalDTO;
import com.springboot.sucursales.dto.VentaDTO;
import com.springboot.sucursales.model.Producto;
import com.springboot.sucursales.model.Sucursal;
import com.springboot.sucursales.model.Venta;

import java.math.BigDecimal;
import java.util.List;

public class Mapper {

    public static ProductoDTO toDTO(Producto producto) {
        if (producto == null) {
            return null;
        }
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad())
                .build();
    }

    public static SucursalDTO toDTO(Sucursal sucursal) {
        if (sucursal == null) {
            return null;
        }
        return SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();
    }

    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) {
            return null;
        }

        List<DetalleVentaDTO> detalle = venta.getDetalle().stream().map(detalleVenta -> DetalleVentaDTO.builder()
                .id(detalleVenta.getId())
                .productoNombre(detalleVenta.getProducto().getNombre())
                .cantidadProducto(detalleVenta.getCantidad())
                .precio(detalleVenta.getPrecio())
                .subtotal(detalleVenta.getPrecio().multiply(BigDecimal.valueOf(detalleVenta.getCantidad())))
                .build()).toList();

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .sucursalId(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }
}
