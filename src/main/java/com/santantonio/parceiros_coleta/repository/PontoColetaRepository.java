package com.santantonio.parceiros_coleta.repository;

import com.santantonio.parceiros_coleta.entity.PontoColeta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PontoColetaRepository extends JpaRepository<PontoColeta, Long> {
    List<PontoColeta> findByStatus(PontoColeta.StatusPonto status);
    List<PontoColeta> findByDoadorId(Long doadorId);
    List<PontoColeta> findByTipoMaterialContainingIgnoreCase(String tipoMaterial);
}
