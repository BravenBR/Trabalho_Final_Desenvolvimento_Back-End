package br.com.biblioteca.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record LivroRequest(
        @NotBlank(message = "Titulo e obrigatorio")
        @Size(max = 180, message = "Titulo deve ter no maximo 180 caracteres")
        String titulo,

        @NotBlank(message = "ISBN e obrigatorio")
        @Size(max = 30, message = "ISBN deve ter no maximo 30 caracteres")
        String isbn,

        @Min(value = 1000, message = "Ano de publicacao deve ser maior ou igual a 1000")
        @Max(value = 2100, message = "Ano de publicacao deve ser menor ou igual a 2100")
        Integer anoPublicacao,

        @NotNull(message = "Autor e obrigatorio")
        @Positive(message = "Autor deve ser um id positivo")
        Long autorId,

        @NotNull(message = "Categoria e obrigatoria")
        @Positive(message = "Categoria deve ser um id positivo")
        Long categoriaId
) {
}
