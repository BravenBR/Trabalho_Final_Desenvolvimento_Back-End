package br.com.biblioteca.exception;

public record CampoErroResponse(
        String campo,
        String mensagem
) {
}
