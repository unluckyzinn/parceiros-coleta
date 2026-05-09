package com.santantonio.parceiros_coleta.service;

import com.santantonio.parceiros_coleta.entity.Agendamento;
import com.santantonio.parceiros_coleta.entity.PontoColeta;
import com.santantonio.parceiros_coleta.repository.AgendamentoRepository;
import com.santantonio.parceiros_coleta.repository.ParceiroRepository;
import com.santantonio.parceiros_coleta.repository.PontoColetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final PontoColetaRepository pontoColetaRepository;
    private final ParceiroRepository parceiroRepository;

    public Agendamento agendar(Agendamento agendamento) {
        Long pontoId = agendamento.getPontoColeta().getId();
        Long parceiroId = agendamento.getParceiro().getId();

        agendamentoRepository.findByPontoColetaIdAndStatus(pontoId, Agendamento.StatusAgendamento.PENDENTE)
                .ifPresent(a -> { throw new RuntimeException("Ponto já possui um agendamento pendente."); });

        PontoColeta ponto = pontoColetaRepository.findById(pontoId)
                .orElseThrow(() -> new RuntimeException("Ponto de coleta não encontrado."));

        ponto.setStatus(PontoColeta.StatusPonto.AGENDADO);
        pontoColetaRepository.save(ponto);

        agendamento.setParceiro(parceiroRepository.findById(parceiroId)
                .orElseThrow(() -> new RuntimeException("Parceiro não encontrado.")));
        agendamento.setPontoColeta(ponto);
        agendamento.setStatus(Agendamento.StatusAgendamento.PENDENTE);

        return agendamentoRepository.save(agendamento);
    }

    public Agendamento cancelar(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        agendamento.setStatus(Agendamento.StatusAgendamento.CANCELADO);
        agendamento.getPontoColeta().setStatus(PontoColeta.StatusPonto.DISPONIVEL);
        pontoColetaRepository.save(agendamento.getPontoColeta());

        return agendamentoRepository.save(agendamento);
    }

    public Agendamento concluir(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        agendamento.setStatus(Agendamento.StatusAgendamento.CONCLUIDO);
        agendamento.getPontoColeta().setStatus(PontoColeta.StatusPonto.COLETADO);
        pontoColetaRepository.save(agendamento.getPontoColeta());

        return agendamentoRepository.save(agendamento);
    }

    public List<Agendamento> listarPorParceiro(Long parceiroId) {
        return agendamentoRepository.findByParceiroId(parceiroId);
    }

    public List<Agendamento> listarPorDoador(Long doadorId) {
        return agendamentoRepository.findByPontoColetaDoadorId(doadorId);
    }
}