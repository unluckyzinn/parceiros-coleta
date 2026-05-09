package com.santantonio.parceiros_coleta.repository;

import com.santantonio.parceiros_coleta.entity.Parceiro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ParceiroRepository extends JpaRepository<Parceiro, Long> {
    Optional<Parceiro> findByEmail(String email);
    boolean existsByCpf(String cpf);
}
