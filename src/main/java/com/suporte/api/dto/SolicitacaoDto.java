package com.suporte.api.dto;

import com.suporte.api.model.Solicitacao.StatusSolicitacao;
import com.suporte.api.model.Solicitacao.TipoProblema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Agrupa os DTOs de entrada/saída da Solicitação.
 * Classe não instanciável - serve apenas de namespace para as classes aninhadas.
 */
public class SolicitacaoDto {

	private SolicitacaoDto() {
	}

	public static class CriaRequest {

		@NotBlank(message = "NIF é obrigatorio")
		private String nif;

		@NotBlank(message = "Nome do solicitante é obrigatorio")
		@Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
		private String nomeSolicitante;

		@NotBlank(message = "O número da sala é obrigatorio")
		private String numeroSala;

		@NotBlank(message = "O código do patrimonio é obrigatorio")
		private String codigoPatrimonio;

		@NotBlank(message = "A descrição é obrigatorio")
		private String descricaoProblema;

		@NotNull(message = "O tipo de problema é obrigatório")
		private TipoProblema tipoProblema;

		public String getNif() { return nif; }
		public void setNif(String nif) { this.nif = nif; }

		public String getNomeSolicitante() { return nomeSolicitante; }
		public void setNomeSolicitante(String nomeSolicitante) { this.nomeSolicitante = nomeSolicitante; }

		public String getNumeroSala() { return numeroSala; }
		public void setNumeroSala(String numeroSala) { this.numeroSala = numeroSala; }

		public String getCodigoPatrimonio() { return codigoPatrimonio; }
		public void setCodigoPatrimonio(String codigoPatrimonio) { this.codigoPatrimonio = codigoPatrimonio; }

		public String getDescricaoProblema() { return descricaoProblema; }
		public void setDescricaoProblema(String descricaoProblema) { this.descricaoProblema = descricaoProblema; }

		public TipoProblema getTipoProblema() { return tipoProblema; }
		public void setTipoProblema(TipoProblema tipoProblema) { this.tipoProblema = tipoProblema; }
	}

	public static class AtualizarRequest {

		@NotBlank(message = "NIF é obrigatorio")
		private String nif;

		@NotBlank(message = "Nome do solicitante é obrigatorio")
		@Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
		private String nomeSolicitante;

		@NotBlank(message = "O número da sala é obrigatorio")
		private String numeroSala;

		@NotBlank(message = "O código do patrimonio é obrigatorio")
		private String codigoPatrimonio;

		@NotBlank(message = "A descrição é obrigatorio")
		private String descricaoProblema;

		@NotNull(message = "O tipo de problema é obrigatório")
		private TipoProblema tipoProblema;

		@NotNull(message = "O status é obrigatório")
		private StatusSolicitacao status;

		public String getNif() { return nif; }
		public void setNif(String nif) { this.nif = nif; }

		public String getNomeSolicitante() { return nomeSolicitante; }
		public void setNomeSolicitante(String nomeSolicitante) { this.nomeSolicitante = nomeSolicitante; }

		public String getNumeroSala() { return numeroSala; }
		public void setNumeroSala(String numeroSala) { this.numeroSala = numeroSala; }

		public String getCodigoPatrimonio() { return codigoPatrimonio; }
		public void setCodigoPatrimonio(String codigoPatrimonio) { this.codigoPatrimonio = codigoPatrimonio; }

		public String getDescricaoProblema() { return descricaoProblema; }
		public void setDescricaoProblema(String descricaoProblema) { this.descricaoProblema = descricaoProblema; }

		public TipoProblema getTipoProblema() { return tipoProblema; }
		public void setTipoProblema(TipoProblema tipoProblema) { this.tipoProblema = tipoProblema; }

		public StatusSolicitacao getStatus() { return status; }
		public void setStatus(StatusSolicitacao status) { this.status = status; }
	}

	public static class AlterarStatusRequest {

		@NotNull(message = "O novo status é obrigatório")
		private StatusSolicitacao status;

		public StatusSolicitacao getStatus() { return status; }
		public void setStatus(StatusSolicitacao status) { this.status = status; }
	}

	public static class Response {

		private Long id;
		private String nif;
		private String nomeSolicitante;
		private String numeroSala;
		private String codigoPatrimonio;
		private String descricaoProblema;
		private String tipoProblema;
		private String status;

		public Long getId() { return id; }
		public void setId(Long id) { this.id = id; }

		public String getNif() { return nif; }
		public void setNif(String nif) { this.nif = nif; }

		public String getNomeSolicitante() { return nomeSolicitante; }
		public void setNomeSolicitante(String nomeSolicitante) { this.nomeSolicitante = nomeSolicitante; }

		public String getNumeroSala() { return numeroSala; }
		public void setNumeroSala(String numeroSala) { this.numeroSala = numeroSala; }

		public String getCodigoPatrimonio() { return codigoPatrimonio; }
		public void setCodigoPatrimonio(String codigoPatrimonio) { this.codigoPatrimonio = codigoPatrimonio; }

		public String getDescricaoProblema() { return descricaoProblema; }
		public void setDescricaoProblema(String descricaoProblema) { this.descricaoProblema = descricaoProblema; }

		public String getTipoProblema() { return tipoProblema; }
		public void setTipoProblema(String tipoProblema) { this.tipoProblema = tipoProblema; }

		public String getStatus() { return status; }
		public void setStatus(String status) { this.status = status; }
	}
}
