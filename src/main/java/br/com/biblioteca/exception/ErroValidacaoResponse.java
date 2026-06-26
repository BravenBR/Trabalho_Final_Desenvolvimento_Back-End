package br.com.biblioteca.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErroValidacaoResponse(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        List<CampoErroResponse> campos
) {
}
