package br.com.biblioteca.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EmprestimoRequest(
        @NotNull(message = "Livro e obrigatorio")
        @Positive(message = "Livro deve ser um id positivo")
        Long livroId,

        @NotNull(message = "Membro e obrigatorio")
        @Positive(message = "Membro deve ser um id positivo")
        Long membroId
) {
}
