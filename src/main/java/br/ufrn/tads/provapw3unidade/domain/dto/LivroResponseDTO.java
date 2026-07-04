package br.ufrn.tads.provapw3unidade.domain.dto;

import java.util.Set;

public record LivroResponseDTO(
        Long id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        EditoraResumoResponseDTO editora,
        Set<AutorResumoResponseDTO> autores,
        boolean possuiResumo
) {
}
