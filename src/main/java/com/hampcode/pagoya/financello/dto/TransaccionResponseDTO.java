package com.hampcode.pagoya.financello.dto;

import com.hampcode.pagoya.financello.model.Transaccion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor


public class TransaccionResponseDTO {
    private Long id;
    private String categoria;
    private String tipo;
    private Double monto;
    private String fecha;
    private Double saldoActual;

    public static TransaccionResponseDTO fromTransaccion(Transaccion transaccion, Double saldoActual){
        return TransaccionResponseDTO.builder()
                .id(transaccion.getId())
                .categoria(transaccion.getCategoria().getNombre())
                .tipo(transaccion.getCategoria().getTipo())
                .monto(transaccion.getMonto())
                .fecha(transaccion.getFecha().toString())
                .saldoActual(saldoActual)
                .build();
    }
}
