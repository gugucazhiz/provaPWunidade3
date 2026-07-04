package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


import java.util.Set;

public record LivroRequestDTO(
        @NotBlank(message ="O titulo é obrigatorio")
        String titulo,

        @NotBlank(message ="O ISBN é obrigatorio")
        String isbn,

        @NotNull(message="O ano de publicação nao pode ser vazio")
        @Positive(message = "O ano de publicação deve ser positivo")
        Integer anoPublicacao,

        @NotNull(message = "A editora é obrigatória")
        Long editoraId,

        Set<Long> autoresIds
){  public LivroRequestDTO{
    if(!isbn.matches("^(?:\\\\d[- ]*){9}[\\\\dxX]$")){
        throw new IllegalArgumentException("ISBN INVALIDO \n Valid one: 0-306-40615-2");
            //Exemplosssss:
//        0-306-40615-2 (Valid ISBN-10)
//        99921-58-10-7 (Valid ISBN-10)
//        0 13 110362 8 (Valid ISBN-10 with spaces)
//        0-8044-2957-X (Valid ISBN-10 with an 'X' checksum)
    }
}
}
