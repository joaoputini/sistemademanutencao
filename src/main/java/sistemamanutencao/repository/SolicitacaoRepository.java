package sistemamanutencao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sistemamanutencao.model.Solicitacao;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {
    
}