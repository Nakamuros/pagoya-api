package com.hampcode.pagoya.financello.service;

import com.hampcode.pagoya.financello.dto.CategoriaResponseDTO;
import com.hampcode.pagoya.financello.dto.CategoriaRequestDTO;


public interface ICategoriaService {
    CategoriaResponseDTO registrarCategoria(CategoriaRequestDTO request);
}
