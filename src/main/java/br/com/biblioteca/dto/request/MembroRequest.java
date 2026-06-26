package br.com.biblioteca.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MembroRequest(
        @NotBlank(message = "Nome e obrigatorio")
        @Size(max = 120, message = "Nome deve ter no maximo 120 caracteres")
        String nome,

        @NotBlank(message = "Email e obrigatorio")
        @Email(message = "Email deve ser valido")
        @Size(max = 160, message = "Email deve ter no maximo 160 caracteres")
        String email,

        @Size(max = 30, message = "Telefone deve ter no maximo 30 caracteres")
        String telefone
) {
}
