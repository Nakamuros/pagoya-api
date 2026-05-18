package com.hampcode.pagoya.financello.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class TransaccionRequestDTO {

    @NotNull(message = "La categoria es necesaria")
    private Long categoriaId;

    @NotBlank(message = "La descripcion es necesaria")
    private String descripcion;

    @NotNull(message = "El monto es necesario")
    @Positive(message = "El monto debe ser mayor que 0")
    private Double monto;

    @NotNull(message = "La fecha es necesaria")
    private String fecha;
}
