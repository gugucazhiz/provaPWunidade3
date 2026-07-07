package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.*;


import java.util.Set;
import java.util.UUID;

public record LivroRequestDTO(

        UUID id,

        @NotBlank(message ="O titulo é obrigatorio")
        @Size(max = 100,message = "Tamanho Maximo do titulo Excedido")
        String titulo,

        @NotBlank(message ="O ISBN é obrigatorio")
        @Size(max = 20,message = "Tamanho Maximo do ISBN Excedido")
        String isbn,

        @NotNull(message="O ano de publicação nao pode ser vazio")
        @Positive(message = "O ano de publicação deve ser positivo")
        @Max(value = 2100,message = "Tamanho Maximo da publicacao Excedida")
        Integer anoPublicacao,

        @NotNull(message = "Id da editora é obrigatório")
        UUID editoraId,

        UUID resumoId,

        Set<UUID> autoresIds
){  public LivroRequestDTO{
    String regex = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$";
    if(id!=null){
        boolean idMatch = id.toString().matches(regex);
        if (!idMatch) {
            throw new IllegalArgumentException("UUID invalido \n Valid one: 123e4567-e89b-12d3-a456-426614174000");
        }
    }

    if(editoraId!=null){
        boolean editoraIdMatch = editoraId.toString().matches(regex);
        if (!editoraIdMatch) {
            throw new IllegalArgumentException("UUID invalido \n Valid one: 123e4567-e89b-12d3-a456-426614174000");
        }
    }


    boolean uuidValidos = autoresIds.stream()
            .allMatch(idstream -> idstream.toString().matches(regex));
    if (!uuidValidos) {
        throw new IllegalArgumentException("UUID invalido \n Valid one: 123e4567-e89b-12d3-a456-426614174000");
    }

    if(!isbn.matches("^(?:\\d[- ]*){9}[\\dxX]$")){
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
