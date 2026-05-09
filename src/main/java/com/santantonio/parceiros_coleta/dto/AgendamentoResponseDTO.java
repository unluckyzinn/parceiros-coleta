package com.santantonio.parceiros_coleta.dto;

import com.santantonio.parceiros_coleta.entity.Agendamento;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgendamentoResponseDTO {
    private Long id;
    private ParceiroResponseDTO parceiro;
    private PontoColetaResponseDTO pontoColeta;
    private LocalDateTime dataHora;
    private Agendamento.StatusAgendamento status;

    public static AgendamentoResponseDTO from(Agendamento a) {
        return AgendamentoResponseDTO.builder()
                .id(a.getId())
                .parceiro(a.getParceiro() != null ? ParceiroResponseDTO.from(a.getParceiro()) : null)
                .pontoColeta(a.getPontoColeta() != null ? PontoColetaResponseDTO.from(a.getPontoColeta()) : null)
                .dataHora(a.getDataHora())
                .status(a.getStatus())
                .build();
    }
}