package com.example.cafe_backend.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PedidoDTO {

    private Long id;
    private String clienteNombre;
    private String celular;
    private String direccion;
    private LocalDateTime fecha;
    private String estado;
    private Double total;

    private List<DetallePedidoDTO> detalles;
}

