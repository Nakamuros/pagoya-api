package com.hampcode.pagoya.financello.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class CategoriaRequestDTO {

    @Size(min = 3) @NotBlank(message = "Nombre es necesario")
    private String nombre;

    @NotBlank(message = "El tipo es necesario")
    @Pattern(regexp = "^(INGRESO|GASTO)$", message = "El campo tipo debe ser INGRESO o GASTO")
    private String tipo;
}

