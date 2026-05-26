package com.example.cafe_backend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductoDTO {
//    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String imagenUrl;
    private Long categoriaId;
//    private Boolean activo;
//    private LocalDateTime fechaCreacion;
}
