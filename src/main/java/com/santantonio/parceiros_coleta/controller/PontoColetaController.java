package com.santantonio.parceiros_coleta.controller;

import com.santantonio.parceiros_coleta.dto.PontoColetaResponseDTO;
import com.santantonio.parceiros_coleta.entity.PontoColeta;
import com.santantonio.parceiros_coleta.service.PontoColetaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pontos-coleta")
@RequiredArgsConstructor
public class PontoColetaController {

    private final PontoColetaService pontoColetaService;

    @PostMapping("/cadastrar")
    public ResponseEntity<PontoColetaResponseDTO> cadastrar(@RequestBody PontoColeta ponto) {
        return ResponseEntity.ok(PontoColetaResponseDTO.from(pontoColetaService.cadastrar(ponto)));
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<PontoColetaResponseDTO>> listarDisponiveis() {
        return ResponseEntity.ok(pontoColetaService.listarDisponiveis().stream()
                .map(PontoColetaResponseDTO::from).toList());
    }

    @GetMapping("/doador/{doadorId}")
    public ResponseEntity<List<PontoColetaResponseDTO>> listarPorDoador(@PathVariable Long doadorId) {
        return ResponseEntity.ok(pontoColetaService.listarPorDoador(doadorId).stream()
                .map(PontoColetaResponseDTO::from).toList());
    }

    @GetMapping("/proximos")
    public ResponseEntity<List<PontoColetaResponseDTO>> listarPorProximidade(
            @RequestParam Double lat,
            @RequestParam Double lng) {
        return ResponseEntity.ok(pontoColetaService.listarPorProximidade(lat, lng).stream()
                .map(PontoColetaResponseDTO::from).toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PontoColetaResponseDTO> atualizar(@PathVariable Long id, @RequestBody PontoColeta dados) {
        return ResponseEntity.ok(PontoColetaResponseDTO.from(pontoColetaService.atualizar(id, dados)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pontoColetaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}