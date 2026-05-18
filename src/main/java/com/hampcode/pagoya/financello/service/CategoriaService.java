package com.hampcode.pagoya.financello.service;


import com.hampcode.pagoya.financello.dto.CategoriaResponseDTO;
import com.hampcode.pagoya.financello.dto.CategoriaRequestDTO;
import com.hampcode.pagoya.financello.model.Categoria;
import com.hampcode.pagoya.financello.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoriaService implements ICategoriaService {
    //se le inyecta el repositorio porque este trae el modelo aceptable para compilar
    private final CategoriaRepository categoriaRepository;

    @Override
    public CategoriaResponseDTO registrarCategoria(CategoriaRequestDTO request){
        //REGLA DEL NEGOCIO EN "REGISTRO DE CATEGORIAS", ver si no existe duplicado
        if (categoriaRepository.existsByNombre(request.getNombre())) {
            throw new RuntimeException("La categoria ya existe");
        }

        Categoria nuevaCategoria = Categoria.builder()
                .nombre(request.getNombre())
                .tipo(request.getTipo())
                .build();

        Categoria categoriaGuardada = categoriaRepository.save(nuevaCategoria);

        return CategoriaResponseDTO.fromCategoria(categoriaGuardada);
    }
}
