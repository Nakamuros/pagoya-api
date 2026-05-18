package com.hampcode.pagoya.financello.dto;

import com.hampcode.pagoya.financello.model.Categoria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class CategoriaResponseDTO {
    private Long id;
    private String nombre;
    private String tipo;

    public static CategoriaResponseDTO fromCategoria(Categoria categoria){
        return CategoriaResponseDTO.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .tipo(categoria.getTipo())
                .build();
    }
}
