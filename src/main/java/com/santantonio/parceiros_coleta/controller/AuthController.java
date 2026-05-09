package com.santantonio.parceiros_coleta.controller;

import com.santantonio.parceiros_coleta.dto.LoginRequest;
import com.santantonio.parceiros_coleta.service.DoadorService;
import com.santantonio.parceiros_coleta.service.ParceiroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final ParceiroService parceiroService;
    private final DoadorService doadorService;

    @PostMapping("/parceiro/login")
    public ResponseEntity<?> loginParceiro(@RequestBody LoginRequest request) {
        try {
            return ResponseEntity.ok(parceiroService.login(request));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @PostMapping("/doador/login")
    public ResponseEntity<?> loginDoador(@RequestBody LoginRequest request) {
        try {
            return ResponseEntity.ok(doadorService.login(request));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}