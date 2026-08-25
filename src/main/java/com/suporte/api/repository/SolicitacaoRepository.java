package com.suporte.api.repository;

import com.suporte.api.model.Solicitacao;
import com.suporte.api.model.Solicitacao.StatusSolicitacao;
import com.suporte.api.model.Solicitacao.TipoProblema;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {

	List<Solicitacao> findByStatus(StatusSolicitacao status);

	List<Solicitacao> findByTipoProblema(TipoProblema tipoProblema);

	List<Solicitacao> findByStatusAndTipoProblema(StatusSolicitacao status, TipoProblema tipoProblema);
}
