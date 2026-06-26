package br.com.biblioteca.dto.response;

public record LivroResponse(
        Long id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        boolean disponivel,
        AutorResponse autor,
        CategoriaResponse categoria
) {
}
