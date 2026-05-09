package com.santantonio.parceiros_coleta.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "pontos_coleta")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PontoColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String endereco;

    private Double latitude;

    private Double longitude;

    @NotBlank
    private String tipoMaterial;

    @Enumerated(EnumType.STRING)
    private StatusPonto status;

    @ManyToOne
    @JoinColumn(name = "doador_id")
    private Doador doador;

    public enum StatusPonto {
        DISPONIVEL, AGENDADO, COLETADO
    }
}
