package com.todoCodeAcademy.PruebaTecSupermercado.dto;

import com.todoCodeAcademy.PruebaTecSupermercado.model.DetalleVenta;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDTO {
    //datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;

    //total de la venta
    private Double total;

    //datos de la sucursal
    private Long idSucursal;

    //lista de detalles
    private List<DetalleVentaDTO> detalle;


}
