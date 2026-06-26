package br.com.biblioteca.dto.response;

public record CategoriaResponse(
        Long id,
        String nome,
        String descricao
) {
}
