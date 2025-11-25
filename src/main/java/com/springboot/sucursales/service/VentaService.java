package com.springboot.sucursales.service;

import com.springboot.sucursales.dto.VentaDTO;
import com.springboot.sucursales.exception.NotFoundException;
import com.springboot.sucursales.mapper.Mapper;
import com.springboot.sucursales.model.DetalleVenta;
import com.springboot.sucursales.model.Producto;
import com.springboot.sucursales.model.Sucursal;
import com.springboot.sucursales.model.Venta;
import com.springboot.sucursales.repository.ProductoRepository;
import com.springboot.sucursales.repository.SucursalRepository;
import com.springboot.sucursales.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaService implements IVentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;

    public VentaService(VentaRepository ventaRepository, ProductoRepository productoRepository,
            SucursalRepository sucursalRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<VentaDTO> obtenerVentas() {
        return ventaRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public VentaDTO obtenerVentaPorId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada con id: " + id));
        return Mapper.toDTO(venta);
    }

    @Override
    public VentaDTO guardarVenta(VentaDTO ventaDTO) {

        Sucursal sucursal = sucursalRepository.findById(ventaDTO.getSucursalId())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada con id: " + ventaDTO.getSucursalId()));

        Venta venta = Venta.builder()
                .id(ventaDTO.getId())
                .fecha(ventaDTO.getFecha())
                .estado(ventaDTO.getEstado())
                .total(ventaDTO.getTotal())
                .sucursal(sucursal)
                .build();

        List<DetalleVenta> detalles = ventaDTO.getDetalle().stream()
                .map(detalleVentaDTO -> createDetalleVenta(detalleVentaDTO, venta))
                .toList();

        venta.setDetalle(detalles);

        return Mapper.toDTO(ventaRepository.save(venta));
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        return ventaRepository.findById(id)
                .map(venta -> {
                    venta.setFecha(ventaDTO.getFecha());
                    venta.setEstado(ventaDTO.getEstado());
                    venta.setTotal(ventaDTO.getTotal());

                    Sucursal sucursal = sucursalRepository.findById(ventaDTO.getSucursalId())
                            .orElseThrow(() -> new NotFoundException(
                                    "Sucursal no encontrada con id: " + ventaDTO.getSucursalId()));
                    venta.setSucursal(sucursal);

                    return ventaRepository.save(venta);
                })
                .map(Mapper::toDTO)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada con id: " + id));
    }

    private DetalleVenta createDetalleVenta(com.springboot.sucursales.dto.DetalleVentaDTO detalleVentaDTO,
            Venta venta) {
        Producto producto = productoRepository.findFirstByNombre(detalleVentaDTO.getProductoNombre())
                .orElseThrow(() -> new NotFoundException(
                        "Producto no encontrado con nombre: " + detalleVentaDTO.getProductoNombre()));

        return DetalleVenta.builder()
                .producto(producto)
                .cantidad(detalleVentaDTO.getCantidadProducto())
                .precio(detalleVentaDTO.getPrecio())
                .venta(venta)
                .build();
    }

    @Override
    public void eliminarVenta(Long id) {
        if (!ventaRepository.existsById(id)) {
            throw new NotFoundException("Venta no encontrada con id: " + id);
        }
        ventaRepository.deleteById(id);
    }
}
