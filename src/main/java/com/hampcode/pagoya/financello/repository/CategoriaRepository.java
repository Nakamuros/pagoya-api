package com.hampcode.pagoya.financello.repository;


import com.hampcode.pagoya.financello.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombre (String nombre);
}
