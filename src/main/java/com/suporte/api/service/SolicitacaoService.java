package com.suporte.api.service;

import com.suporte.api.dto.SolicitacaoDto;
import com.suporte.api.exception.RecursoNaoEncontradoException;
import com.suporte.api.exception.RegraDeNegocioException;
import com.suporte.api.model.Solicitacao;
import com.suporte.api.model.Solicitacao.StatusSolicitacao;
import com.suporte.api.model.Solicitacao.TipoProblema;
import com.suporte.api.repository.SolicitacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SolicitacaoService {

	private final SolicitacaoRepository repository;

	@Autowired
	public SolicitacaoService(SolicitacaoRepository repository) {
		this.repository = repository;
	}

	// Create
	@Transactional
	public SolicitacaoDto.Response criar(SolicitacaoDto.CriaRequest request) {
		Solicitacao solicitacao = new Solicitacao();
		solicitacao.setNif(request.getNif());
		solicitacao.setNomeSolicitante(request.getNomeSolicitante());
		solicitacao.setNumeroSala(request.getNumeroSala());
		solicitacao.setCodigoPatrimonio(request.getCodigoPatrimonio());
		solicitacao.setDescricaoProblema(request.getDescricaoProblema());
		solicitacao.setTipoProblema(request.getTipoProblema());
		// status não definido - usa o padrão PENDENTE da entidade

		Solicitacao salva = repository.save(solicitacao);
		return toResponse(salva);
	}

	// Read - listagem com filtros opcionais
	@Transactional(readOnly = true)
	public List<SolicitacaoDto.Response> listar(TipoProblema tipo, StatusSolicitacao status) {
		List<Solicitacao> lista;

		if (tipo != null && status != null) {
			lista = repository.findByStatusAndTipoProblema(status, tipo);
		} else if (tipo != null) {
			lista = repository.findByTipoProblema(tipo);
		} else if (status != null) {
			lista = repository.findByStatus(status);
		} else {
			lista = repository.findAll();
		}

		return lista.stream().map(this::toResponse).toList();
	}

	// Read - por id
	@Transactional(readOnly = true)
	public SolicitacaoDto.Response buscarPorId(Long id) {
		Solicitacao solicitacao = repository.findById(id)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada. ID: " + id));
		return toResponse(solicitacao);
	}

	// Update
	@Transactional
	public SolicitacaoDto.Response atualizar(Long id, SolicitacaoDto.AtualizarRequest request) {
		Solicitacao existente = repository.findById(id)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada. ID: " + id));

		existente.setNif(request.getNif());
		existente.setNomeSolicitante(request.getNomeSolicitante());
		existente.setNumeroSala(request.getNumeroSala());
		existente.setCodigoPatrimonio(request.getCodigoPatrimonio());
		existente.setDescricaoProblema(request.getDescricaoProblema());
		existente.setTipoProblema(request.getTipoProblema());
		existente.setStatus(request.getStatus());

		return toResponse(repository.save(existente));
	}

	// Update - status
	@Transactional
	public SolicitacaoDto.Response alterarStatus(Long id, StatusSolicitacao novoStatus) {
		Solicitacao solicitacao = repository.findById(id)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada. ID: " + id));

		validarTransicaoDeStatus(solicitacao.getStatus(), novoStatus);
		solicitacao.setStatus(novoStatus);
		return toResponse(repository.save(solicitacao));
	}

	// Delete
	@Transactional
	public void excluir(Long id) {
		if (!repository.existsById(id)) {
			throw new RecursoNaoEncontradoException("Solicitação não encontrada. ID: " + id);
		}
		repository.deleteById(id);
	}

	private SolicitacaoDto.Response toResponse(Solicitacao s) {
		SolicitacaoDto.Response dto = new SolicitacaoDto.Response();
		dto.setId(s.getId());
		dto.setNif(s.getNif());
		dto.setNomeSolicitante(s.getNomeSolicitante());
		dto.setNumeroSala(s.getNumeroSala());
		dto.setCodigoPatrimonio(s.getCodigoPatrimonio());
		dto.setDescricaoProblema(s.getDescricaoProblema());
		dto.setTipoProblema(s.getTipoProblema().name());
		dto.setStatus(s.getStatus().name());
		return dto;
	}

	private void validarTransicaoDeStatus(StatusSolicitacao atual, StatusSolicitacao novo) {
		// Regras de negócio:
		// - Uma solicitação CONCLUIDA não pode mudar de status.
		// - Uma solicitação EM_ANDAMENTO não pode voltar para PENDENTE.
		boolean transicaoInvalida = (atual == StatusSolicitacao.CONCLUIDO)
				|| (atual == StatusSolicitacao.EM_ANDAMENTO && novo == StatusSolicitacao.PENDENTE);

		if (transicaoInvalida) {
			throw new RegraDeNegocioException(
					"Transição de status inválida: " + atual.name() + " -> " + novo.name());
		}
	}
}
