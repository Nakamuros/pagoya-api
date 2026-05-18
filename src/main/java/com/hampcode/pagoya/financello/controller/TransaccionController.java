package com.hampcode.pagoya.financello.controller;

import com.hampcode.pagoya.financello.dto.PerfilFinancieroResponseDTO;
import com.hampcode.pagoya.financello.dto.TransaccionRequestDTO;
import com.hampcode.pagoya.financello.dto.TransaccionResponseDTO;
import com.hampcode.pagoya.financello.service.ITransaccionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class TransaccionController {

    private final ITransaccionService transaccionService;

    @PostMapping("/transacciones")
    public ResponseEntity<TransaccionResponseDTO> registrar(@Valid @RequestBody TransaccionRequestDTO request) {
        TransaccionResponseDTO response = transaccionService.registrarTransaccion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/perfil-financiero")
    public ResponseEntity<PerfilFinancieroResponseDTO> obtenerPerfil() {
        PerfilFinancieroResponseDTO response = transaccionService.obtenerPerfilFinanciero();

        // ResponseEntity.ok() es un atajo elegante para devolver un HttpStatus.OK (200)
        return ResponseEntity.ok(response);
    }
}
