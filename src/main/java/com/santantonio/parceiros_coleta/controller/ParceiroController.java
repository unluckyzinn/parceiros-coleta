package com.santantonio.parceiros_coleta.controller;

import com.santantonio.parceiros_coleta.dto.ParceiroResponseDTO;
import com.santantonio.parceiros_coleta.entity.Parceiro;
import com.santantonio.parceiros_coleta.service.ParceiroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/parceiros")
@RequiredArgsConstructor
public class ParceiroController {

    private final ParceiroService parceiroService;

    @PostMapping("/cadastrar")
    public ResponseEntity<ParceiroResponseDTO> cadastrar(@RequestBody Parceiro parceiro) {
        return ResponseEntity.ok(ParceiroResponseDTO.from(parceiroService.cadastrar(parceiro)));
    }

    @GetMapping
    public ResponseEntity<List<ParceiroResponseDTO>> listar() {
        return ResponseEntity.ok(parceiroService.listar().stream()
                .map(ParceiroResponseDTO::from).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParceiroResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ParceiroResponseDTO.from(parceiroService.buscarPorId(id)));
    }
}