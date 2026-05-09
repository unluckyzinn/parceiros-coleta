package com.santantonio.parceiros_coleta.dto;

import com.santantonio.parceiros_coleta.entity.PontoColeta;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PontoColetaResponseDTO {
    private Long id;
    private String endereco;
    private Double latitude;
    private Double longitude;
    private String tipoMaterial;
    private PontoColeta.StatusPonto status;
    private DoadorResponseDTO doador;

    public static PontoColetaResponseDTO from(PontoColeta p) {
        return PontoColetaResponseDTO.builder()
                .id(p.getId())
                .endereco(p.getEndereco())
                .latitude(p.getLatitude())
                .longitude(p.getLongitude())
                .tipoMaterial(p.getTipoMaterial())
                .status(p.getStatus())
                .doador(p.getDoador() != null ? DoadorResponseDTO.from(p.getDoador()) : null)
                .build();
    }
}