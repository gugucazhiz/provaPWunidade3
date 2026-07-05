package br.ufrn.tads.provapw3unidade.domain.dto;

import java.util.UUID;

public record ResumoLivroResponseDTO(
        UUID id,
        String texto
) {
}
