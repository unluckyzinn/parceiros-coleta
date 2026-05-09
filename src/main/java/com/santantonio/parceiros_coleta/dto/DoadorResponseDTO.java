package com.santantonio.parceiros_coleta.dto;

import com.santantonio.parceiros_coleta.entity.Doador;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoadorResponseDTO {
    private Long id;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;

    public static DoadorResponseDTO from(Doador d) {
        return DoadorResponseDTO.builder()
                .id(d.getId())
                .nome(d.getNome())
                .endereco(d.getEndereco())
                .telefone(d.getTelefone())
                .email(d.getEmail())
                .build();
    }
}