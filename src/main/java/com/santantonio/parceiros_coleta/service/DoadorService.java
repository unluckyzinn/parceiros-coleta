package com.santantonio.parceiros_coleta.service;

import com.santantonio.parceiros_coleta.dto.LoginRequest;
import com.santantonio.parceiros_coleta.dto.LoginResponse;
import com.santantonio.parceiros_coleta.entity.Doador;
import com.santantonio.parceiros_coleta.repository.DoadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoadorService {

    private final DoadorRepository doadorRepository;
    private final PasswordEncoder passwordEncoder;

    public Doador cadastrar(Doador doador) {
        doador.setSenha(passwordEncoder.encode(doador.getSenha()));
        return doadorRepository.save(doador);
    }

    public LoginResponse login(LoginRequest request) {
        Doador doador = doadorRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        if (!passwordEncoder.matches(request.getSenha(), doador.getSenha())) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        return LoginResponse.builder()
                .id(doador.getId())
                .nome(doador.getNome())
                .email(doador.getEmail())
                .tipo("doador")
                .build();
    }

    public List<Doador> listar() {
        return doadorRepository.findAll();
    }

    public Doador buscarPorId(Long id) {
        return doadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doador não encontrado."));
    }
}
