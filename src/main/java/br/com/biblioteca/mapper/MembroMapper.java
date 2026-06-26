package br.com.biblioteca.mapper;

import br.com.biblioteca.dto.response.MembroResponse;
import br.com.biblioteca.model.Membro;

public final class MembroMapper {

    private MembroMapper() {
    }

    public static MembroResponse toResponse(Membro membro) {
        return new MembroResponse(
                membro.getId(),
                membro.getNome(),
                membro.getEmail(),
                membro.getTelefone(),
                membro.getDataCadastro()
        );
    }
}
