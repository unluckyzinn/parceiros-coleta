package com.santantonio.parceiros_coleta.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private Long id;
    private String nome;
    private String email;
    private String tipo;
}