package com.hampcode.pagoya.financello.controller;

import com.hampcode.pagoya.financello.dto.CategoriaRequestDTO;
import com.hampcode.pagoya.financello.dto.CategoriaResponseDTO;
import com.hampcode.pagoya.financello.service.ICategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final ICategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> registrar(@Valid @RequestBody CategoriaRequestDTO request) {
        CategoriaResponseDTO response = categoriaService.registrarCategoria(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
