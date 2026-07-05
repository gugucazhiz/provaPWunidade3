package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResumoLivroRequestDTO(
        @NotBlank(message ="O Texto é obrigatorio")
        @Size(max = 1000,message = "Tamanho Maximo do texto Excedido \n deve ser <1000 Caracteres")
        String texto
) {
}
