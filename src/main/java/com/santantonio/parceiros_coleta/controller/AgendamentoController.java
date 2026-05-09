package com.santantonio.parceiros_coleta.controller;

import com.santantonio.parceiros_coleta.dto.AgendamentoResponseDTO;
import com.santantonio.parceiros_coleta.entity.Agendamento;
import com.santantonio.parceiros_coleta.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping("/agendar")
    public ResponseEntity<AgendamentoResponseDTO> agendar(@RequestBody Agendamento agendamento) {
        return ResponseEntity.ok(AgendamentoResponseDTO.from(agendamentoService.agendar(agendamento)));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<AgendamentoResponseDTO> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(AgendamentoResponseDTO.from(agendamentoService.cancelar(id)));
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<AgendamentoResponseDTO> concluir(@PathVariable Long id) {
        return ResponseEntity.ok(AgendamentoResponseDTO.from(agendamentoService.concluir(id)));
    }

    @GetMapping("/parceiro/{parceiroId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorParceiro(@PathVariable Long parceiroId) {
        return ResponseEntity.ok(agendamentoService.listarPorParceiro(parceiroId).stream()
                .map(AgendamentoResponseDTO::from).toList());
    }

    @GetMapping("/doador/{doadorId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorDoador(@PathVariable Long doadorId) {
        return ResponseEntity.ok(agendamentoService.listarPorDoador(doadorId).stream()
                .map(AgendamentoResponseDTO::from).toList());
    }
}