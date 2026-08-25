package com.suporte.api.controller;

import com.suporte.api.dto.SolicitacaoDto;
import com.suporte.api.model.Solicitacao.StatusSolicitacao;
import com.suporte.api.model.Solicitacao.TipoProblema;
import com.suporte.api.service.SolicitacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/solicitacoes")
public class SolicitacaoController {

	private final SolicitacaoService service;

	@Autowired
	public SolicitacaoController(SolicitacaoService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<SolicitacaoDto.Response> criar(@Valid @RequestBody SolicitacaoDto.CriaRequest request) {
		SolicitacaoDto.Response criada = service.criar(request);
		return ResponseEntity.created(URI.create("/api/solicitacoes/" + criada.getId())).body(criada);
	}

	@GetMapping
	public ResponseEntity<List<SolicitacaoDto.Response>> listar(
			@RequestParam(required = false) TipoProblema tipo,
			@RequestParam(required = false) StatusSolicitacao status) {
		return ResponseEntity.ok(service.listar(tipo, status));
	}

	@GetMapping("/{id}")
	public ResponseEntity<SolicitacaoDto.Response> buscarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(service.buscarPorId(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<SolicitacaoDto.Response> atualizar(
			@PathVariable Long id,
			@Valid @RequestBody SolicitacaoDto.AtualizarRequest request) {
		return ResponseEntity.ok(service.atualizar(id, request));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<SolicitacaoDto.Response> alterarStatus(
			@PathVariable Long id,
			@Valid @RequestBody SolicitacaoDto.AlterarStatusRequest request) {
		return ResponseEntity.ok(service.alterarStatus(id, request.getStatus()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.noContent().build();
	}
}
