package br.com.biblioteca.dto.response;

import java.time.LocalDate;

public record MembroResponse(
        Long id,
        String nome,
        String email,
        String telefone,
        LocalDate dataCadastro
) {
}
