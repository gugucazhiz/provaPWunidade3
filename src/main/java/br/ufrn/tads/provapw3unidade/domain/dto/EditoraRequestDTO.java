package br.ufrn.tads.provapw3unidade.domain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;


public record EditoraRequestDTO(
        @NotBlank(message ="O nome é obrigatorio")
        @Max(value = 50,message = "Tamanho Maximo do nome Excedido")
        String nome,

        @NotBlank(message ="O cnpj é obrigatorio")
        @Max(value = 20,message = "Tamanho Maximo do cnpj Excedido")
        String cnpj

) { public EditoraRequestDTO{
    if(!cnpj.matches("^(\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}|\\d{14})$")){
        throw new IllegalArgumentException("CNPJ invalido \n Valid Ones: 12345678000195 , 12.345.678/0001-95");
    }
}
}
