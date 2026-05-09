package com.santantonio.parceiros_coleta.service;

import com.santantonio.parceiros_coleta.entity.PontoColeta;
import com.santantonio.parceiros_coleta.repository.PontoColetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PontoColetaService {

    private final PontoColetaRepository pontoColetaRepository;

    public PontoColeta cadastrar(PontoColeta ponto) {
        ponto.setStatus(PontoColeta.StatusPonto.DISPONIVEL);
        return pontoColetaRepository.save(ponto);
    }

    public List<PontoColeta> listarDisponiveis() {
        return pontoColetaRepository.findByStatus(PontoColeta.StatusPonto.DISPONIVEL);
    }

    public List<PontoColeta> listarPorDoador(Long doadorId) {
        return pontoColetaRepository.findByDoadorId(doadorId);
    }

    public List<PontoColeta> listarPorProximidade(Double latAtual, Double lngAtual) {
        return pontoColetaRepository.findByStatus(PontoColeta.StatusPonto.DISPONIVEL)
                .stream()
                .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
                .sorted(Comparator.comparingDouble(p -> calcularDistancia(latAtual, lngAtual, p.getLatitude(), p.getLongitude())))
                .toList();
    }

    public PontoColeta atualizar(Long id, PontoColeta dados) {
        PontoColeta ponto = pontoColetaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ponto de coleta não encontrado."));
        ponto.setEndereco(dados.getEndereco());
        ponto.setTipoMaterial(dados.getTipoMaterial());
        ponto.setLatitude(dados.getLatitude());
        ponto.setLongitude(dados.getLongitude());
        return pontoColetaRepository.save(ponto);
    }

    public void deletar(Long id) {
        pontoColetaRepository.deleteById(id);
    }

    // Fórmula de Haversine — calcula distância em km entre dois pontos geográficos
    private double calcularDistancia(double lat1, double lng1, double lat2, double lng2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
