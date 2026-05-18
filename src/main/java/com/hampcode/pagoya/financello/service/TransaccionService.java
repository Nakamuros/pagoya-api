package com.hampcode.pagoya.financello.service;

import com.hampcode.pagoya.financello.dto.PerfilFinancieroResponseDTO;
import com.hampcode.pagoya.financello.dto.TransaccionRequestDTO;
import com.hampcode.pagoya.financello.dto.TransaccionResponseDTO;
import com.hampcode.pagoya.financello.exception.ResourceNotFoundException;
import com.hampcode.pagoya.financello.model.Categoria;
import com.hampcode.pagoya.financello.model.Transaccion;
import com.hampcode.pagoya.financello.repository.CategoriaRepository;
import com.hampcode.pagoya.financello.repository.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransaccionService implements ITransaccionService {
    //Se inyecta el repositorio porque este trae el modelo aceptable para compilar
    private final TransaccionRepository transaccionRepository;
    private final CategoriaRepository categoriaRepository;

    @Override
    public TransaccionResponseDTO registrarTransaccion(TransaccionRequestDTO request) {
        //REGLA DEL NEGOCIO "REGISTRO DE TRANSACCIONES"

        //verificar que la categoria ya exista
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        //convervtir string a localdate
        LocalDate fechaTransaccion = LocalDate.parse(request.getFecha());
        if (fechaTransaccion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de la transacción no puede ser futura");
        }
        //saldo acumulado
        List<Transaccion> historial = transaccionRepository.findAll();
        Double saldoAcumulado = 0.0;

        //calcular el saldo acumulado
        for (Transaccion t : historial) {
            // Aquí usamos 't' para leer los datos del pasado, NO usamos 'categoria' ni 'request'
            if ("INGRESO".equals(t.getCategoria().getTipo())) {
                saldoAcumulado += t.getMonto();
            } else if ("GASTO".equals(t.getCategoria().getTipo())) {
                saldoAcumulado -= t.getMonto();
            }
        }

        // 2. AHORA SÍ, aplicamos el monto de la NUEVA petición al saldo que ya calculamos
        if ("INGRESO".equals(categoria.getTipo())) {
            saldoAcumulado += request.getMonto();
        } else if ("GASTO".equals(categoria.getTipo())) {
            saldoAcumulado -= request.getMonto();
        }

        //construir la identidad
        Transaccion nuevaTransaccion = Transaccion.builder()
                .categoria(categoria)
                .monto(request.getMonto())
                .fecha(fechaTransaccion)
                .descripcion(request.getDescripcion())
                .build();

        //guardar en la bd
        Transaccion guardarTransaccion = transaccionRepository.save(nuevaTransaccion);

        return TransaccionResponseDTO.fromTransaccion(guardarTransaccion, saldoAcumulado);

    }
    @Override
    public PerfilFinancieroResponseDTO obtenerPerfilFinanciero() {
        // 1. Traer todas las transacciones de la base de datos
        List<Transaccion> historial = transaccionRepository.findAll();

        // 2. Regla de negocio: Si no hay transacciones, lanzar excepción [cite: 89, 93]
        if (historial.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron transacciones registradas para generar el reporte."); // [cite: 99]
        }

        Double totalIngresos = 0.0;
        Double totalGastos = 0.0;

        // 3. Sumar cuánto entró y cuánto salió
        for (Transaccion t : historial) {
            if ("INGRESO".equals(t.getCategoria().getTipo())) {
                totalIngresos += t.getMonto();
            } else if ("GASTO".equals(t.getCategoria().getTipo())) {
                totalGastos += t.getMonto();
            }
        }

        // 4. Calcular el saldo neto
        Double saldoNeto = totalIngresos - totalGastos;

        // 5. Determinar el perfil según las reglas del examen [cite: 94]
        String perfilUsuario;
        if (totalGastos > totalIngresos) {
            perfilUsuario = "Usuario gastador"; //
        } else if (totalGastos.equals(totalIngresos)) {
            perfilUsuario = "Usuario equilibrado"; //
        } else {
            perfilUsuario = "Usuario ahorrador"; //
        }

        // 6. Armar el DTO de respuesta y enviarlo [cite: 98, 99]
        return PerfilFinancieroResponseDTO.builder()
                .ingresos(totalIngresos)
                .gastos(totalGastos)
                .saldo(saldoNeto)
                .perfil(perfilUsuario)
                .build();
    }
}
