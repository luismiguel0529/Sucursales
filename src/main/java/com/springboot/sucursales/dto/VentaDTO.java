package com.springboot.sucursales.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDTO {
    // datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;
    // Datos de la sucursal
    @NotNull(message = "El ID de la sucursal es obligatorio")
    private Long sucursalId;

    // Lista de detalles
    @NotEmpty(message = "La venta debe tener al menos un detalle")
    @Valid
    private List<DetalleVentaDTO> detalle;

    // Total de la venta
    private BigDecimal total;
}
