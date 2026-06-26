package br.com.biblioteca.dto.response;

import br.com.biblioteca.model.StatusEmprestimo;

import java.time.LocalDate;

public record EmprestimoResponse(
        Long id,
        LivroResponse livro,
        MembroResponse membro,
        LocalDate dataEmprestimo,
        LocalDate dataDevolucao,
        StatusEmprestimo status
) {
}
