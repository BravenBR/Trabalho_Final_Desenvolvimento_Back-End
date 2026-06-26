package br.com.biblioteca.mapper;

import br.com.biblioteca.dto.response.CategoriaResponse;
import br.com.biblioteca.model.Categoria;

public final class CategoriaMapper {

    private CategoriaMapper() {
    }

    public static CategoriaResponse toResponse(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }
}
