package com.example.cafe_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EstadoDTO{
    @NotBlank(message = "El campo estado es obligatorio")
    private String estado;
}