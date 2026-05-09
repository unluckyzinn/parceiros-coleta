package com.santantonio.parceiros_coleta.repository;

import com.santantonio.parceiros_coleta.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByParceiroId(Long parceiroId);
    List<Agendamento> findByPontoColetaDoadorId(Long doadorId);
    Optional<Agendamento> findByPontoColetaIdAndStatus(Long pontoColetaId, Agendamento.StatusAgendamento status);
}
