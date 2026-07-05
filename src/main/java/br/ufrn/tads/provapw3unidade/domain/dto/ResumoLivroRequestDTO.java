package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ResumoLivroRequestDTO(
        @NotBlank(message ="O Texto é obrigatorio")
        @Size(max = 1000,message = "Tamanho Maximo do texto Excedido \n deve ser <1000 Caracteres")
        String texto,

        UUID livroId
) { public ResumoLivroRequestDTO{
    String regex = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$";

    boolean idLivro = livroId.toString().matches(regex);
    if (!idLivro) {
        throw new IllegalArgumentException("UUID invalido \n Valid one: 123e4567-e89b-12d3-a456-426614174000");
    }
}
}
