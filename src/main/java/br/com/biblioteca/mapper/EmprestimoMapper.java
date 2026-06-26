package br.com.biblioteca.mapper;

import br.com.biblioteca.dto.response.EmprestimoResponse;
import br.com.biblioteca.model.Emprestimo;

public final class EmprestimoMapper {

    private EmprestimoMapper() {
    }

    public static EmprestimoResponse toResponse(Emprestimo emprestimo) {
        return new EmprestimoResponse(
                emprestimo.getId(),
                LivroMapper.toResponse(emprestimo.getLivro()),
                MembroMapper.toResponse(emprestimo.getMembro()),
                emprestimo.getDataEmprestimo(),
                emprestimo.getDataDevolucao(),
                emprestimo.getStatus()
        );
    }
}
