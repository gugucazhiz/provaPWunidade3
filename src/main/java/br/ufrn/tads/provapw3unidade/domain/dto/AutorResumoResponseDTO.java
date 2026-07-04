package br.ufrn.tads.provapw3unidade.domain.dto;

import java.util.UUID;

public record AutorResumoResponseDTO(
        UUID id,
        String nome,
        String nacionalidade
) {
}
