package br.com.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AutorRequest(
        @NotBlank(message = "Nome e obrigatorio")
        @Size(max = 120, message = "Nome deve ter no maximo 120 caracteres")
        String nome,

        @Size(max = 80, message = "Nacionalidade deve ter no maximo 80 caracteres")
        String nacionalidade,

        @PastOrPresent(message = "Data de nascimento nao pode ser futura")
        LocalDate dataNascimento
) {
}
