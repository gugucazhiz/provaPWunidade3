package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


import java.util.Set;

public record LivroRequestDTO(
        @NotBlank(message ="O titulo é obrigatorio")
        @Max(value = 100,message = "Tamanho Maximo do titulo Excedido")
        String titulo,

        @NotBlank(message ="O ISBN é obrigatorio")
        @Max(value = 20,message = "Tamanho Maximo do ISBN Excedido")
        String isbn,

        @NotNull(message="O ano de publicação nao pode ser vazio")
        @Positive(message = "O ano de publicação deve ser positivo")
        @Max(value = 2100,message = "Tamanho Maximo da publicacao Excedida")
        Integer anoPublicacao,

        @NotNull(message = "Id da editora é obrigatório")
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
    if(!titulo.matches("^[A-Z][a-z0-9]*(\\s[A-Z][a-z0-9]*)*$")) {
        throw new IllegalArgumentException("Titulo invalido \n Valid ones:\"Java\", \"Design Patterns\", \"O Codificador Limpo\", \"Seu Titulo 123\"");
    }
}
}
