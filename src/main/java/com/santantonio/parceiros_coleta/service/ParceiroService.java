package com.santantonio.parceiros_coleta.service;

import com.santantonio.parceiros_coleta.dto.LoginRequest;
import com.santantonio.parceiros_coleta.dto.LoginResponse;
import com.santantonio.parceiros_coleta.entity.Parceiro;
import com.santantonio.parceiros_coleta.repository.ParceiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParceiroService {

    private final ParceiroRepository parceiroRepository;
    private final PasswordEncoder passwordEncoder;

    public Parceiro cadastrar(Parceiro parceiro) {
        if (parceiroRepository.existsByCpf(parceiro.getCpf())) {
            throw new RuntimeException("CPF já cadastrado.");
        }
        parceiro.setSenha(passwordEncoder.encode(parceiro.getSenha()));
        return parceiroRepository.save(parceiro);
    }

    public LoginResponse login(LoginRequest request) {
        Parceiro parceiro = parceiroRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        if (!passwordEncoder.matches(request.getSenha(), parceiro.getSenha())) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        return LoginResponse.builder()
                .id(parceiro.getId())
                .nome(parceiro.getNome())
                .email(parceiro.getEmail())
                .tipo("parceiro")
                .build();
    }

    public List<Parceiro> listar() {
        return parceiroRepository.findAll();
    }

    public Parceiro buscarPorId(Long id) {
        return parceiroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parceiro não encontrado."));
    }
}