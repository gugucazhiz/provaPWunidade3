package br.ufrn.tads.provapw3unidade.domain.dto;

import java.util.UUID;

public record EditoraResumoResponseDTO(
        UUID id,
        String texto,
        String cnpj
) {
}
