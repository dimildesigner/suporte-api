package com.suporte.api.exception;

public class RecursoNaoEncontradoException extends RuntimeException {
	public RecursoNaoEncontradoException(String mensagem) {
		super(mensagem);
	}

	public RecursoNaoEncontradoException(String recurso, Long id) {
		super(recurso + " não encontrado. ID: " + id);
	}
}
