package com.suporte.api.exception;

// Estendendo RuntimeException para permitir que seja lançada diretamente no Service
public class ApiExceptions extends RuntimeException {

    public ApiExceptions(String message) {
        super(message);
    }

    public static class RecursoNaoEncontradoException extends RuntimeException {
        public RecursoNaoEncontradoException(String message) {
            super(message);
        }
    }

    public static class RegraDeNegocioException extends RuntimeException {
        public RegraDeNegocioException(String message) {
            super(message);
        }
    }
}