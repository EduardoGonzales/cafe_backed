package com.example.cafe_backend.repository;

import com.example.cafe_backend.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Long> {

    List<Producto> findByActivoTrue();

    List<Producto> findByActivoTrueAndCategoriaId(Long categoriaId);
}
