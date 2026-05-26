package com.example.cafe_backend.dto;

import lombok.Data;



@Data
public class DetallePedidoDTO {

    private Long productoId;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;
}
