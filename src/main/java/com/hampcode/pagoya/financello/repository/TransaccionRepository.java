package com.hampcode.pagoya.financello.repository;

import com.hampcode.pagoya.financello.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
}
