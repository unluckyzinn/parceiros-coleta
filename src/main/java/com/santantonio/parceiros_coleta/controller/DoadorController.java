package com.santantonio.parceiros_coleta.controller;

import com.santantonio.parceiros_coleta.dto.DoadorResponseDTO;
import com.santantonio.parceiros_coleta.entity.Doador;
import com.santantonio.parceiros_coleta.service.DoadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doadores")
@RequiredArgsConstructor
public class DoadorController {

    private final DoadorService doadorService;

    @PostMapping("/cadastrar")
    public ResponseEntity<DoadorResponseDTO> cadastrar(@RequestBody Doador doador) {
        return ResponseEntity.ok(DoadorResponseDTO.from(doadorService.cadastrar(doador)));
    }

    @GetMapping
    public ResponseEntity<List<DoadorResponseDTO>> listar() {
        return ResponseEntity.ok(doadorService.listar().stream()
                .map(DoadorResponseDTO::from).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoadorResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(DoadorResponseDTO.from(doadorService.buscarPorId(id)));
    }
}