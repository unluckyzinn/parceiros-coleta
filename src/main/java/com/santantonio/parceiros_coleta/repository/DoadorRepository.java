package com.santantonio.parceiros_coleta.repository;

import com.santantonio.parceiros_coleta.entity.Doador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DoadorRepository extends JpaRepository<Doador, Long> {
    Optional<Doador> findByEmail(String email);
}
