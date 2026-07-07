package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.*;

import java.util.Set;
import java.util.UUID;

public record AutorRequestDTO(
        @NotBlank(message ="O titulo é obrigatorio")
        @Size(max = 100,message = "Tamanho Maximo do titulo Excedido")
        String nome,

        @NotBlank(message ="O titulo é obrigatorio")
        @Size(max = 100,message = "Tamanho Maximo da nacionalidade Excedida")
        String nacionalidade,

        Set<UUID> livrosIds
) {
    public AutorRequestDTO {
        if(livrosIds != null){
            boolean uuidValidos = livrosIds.stream()
                    .allMatch(id -> id.toString().matches("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$"));
            if (!uuidValidos) {
                throw new IllegalArgumentException("UUID invalido \n Valid one: 123e4567-e89b-12d3-a456-426614174000");
            }
        }

        if (!nacionalidade.matches("^[A-Z][a-z0-9]*(\\s[A-Z][a-z0-9]*)*$")) {
            throw new IllegalArgumentException("Titulo invalido \n Valid ones:\"Davi\", \"Gostavo\", \"Gustavo Martins\", \"Gustavo\"");
        }
    }
}
