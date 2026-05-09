package com.santantonio.parceiros_coleta.dto;

import com.santantonio.parceiros_coleta.entity.Parceiro;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParceiroResponseDTO {
    private Long id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    public static ParceiroResponseDTO from(Parceiro p) {
        return ParceiroResponseDTO.builder()
                .id(p.getId())
                .nome(p.getNome())
                .cpf(p.getCpf())
                .telefone(p.getTelefone())
                .email(p.getEmail())
                .build();
    }
}
