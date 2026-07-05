package br.ufrn.tads.provapw3unidade.domain.dto;

import java.util.Set;
import java.util.UUID;

public record LivroResponseDTO (
        UUID id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        EditoraResumoResponseDTO editora,
        Set<AutorResumoResponseDTO> autores,
        boolean possuiResumo
) {
}
