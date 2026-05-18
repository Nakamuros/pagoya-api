package com.hampcode.pagoya.financello.service;


import com.hampcode.pagoya.financello.dto.PerfilFinancieroResponseDTO;
import com.hampcode.pagoya.financello.dto.TransaccionRequestDTO;
import com.hampcode.pagoya.financello.dto.TransaccionResponseDTO;

public interface ITransaccionService {
    TransaccionResponseDTO registrarTransaccion(TransaccionRequestDTO request);

    PerfilFinancieroResponseDTO obtenerPerfilFinanciero();
}
