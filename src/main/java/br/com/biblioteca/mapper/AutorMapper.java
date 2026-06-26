package br.com.biblioteca.mapper;

import br.com.biblioteca.dto.response.AutorResponse;
import br.com.biblioteca.model.Autor;

public final class AutorMapper {

    private AutorMapper() {
    }

    public static AutorResponse toResponse(Autor autor) {
        return new AutorResponse(
                autor.getId(),
                autor.getNome(),
                autor.getNacionalidade(),
                autor.getDataNascimento()
        );
    }
}
