package com.hampcode.pagoya.financello.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @NoArgsConstructor @AllArgsConstructor

public class PerfilFinancieroResponseDTO {
    private Double ingresos;
    private Double gastos;
    private Double saldo;
    private String perfil;
}
