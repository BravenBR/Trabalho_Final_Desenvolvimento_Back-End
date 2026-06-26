package br.com.biblioteca.mapper;

import br.com.biblioteca.dto.response.LivroResponse;
import br.com.biblioteca.model.Livro;

public final class LivroMapper {

    private LivroMapper() {
    }

    public static LivroResponse toResponse(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.isDisponivel(),
                AutorMapper.toResponse(livro.getAutor()),
                CategoriaMapper.toResponse(livro.getCategoria())
        );
    }
}
