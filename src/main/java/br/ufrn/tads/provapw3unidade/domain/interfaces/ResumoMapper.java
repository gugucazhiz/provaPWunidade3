package br.ufrn.tads.provapw3unidade.domain.interfaces;

import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.ResumoLivro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResumoMapper {

    @Mapping(target = "livro", ignore = true)

    ResumoLivro toEntity(ResumoLivroRequestDTO resumoLivroRequestDTO);

    ResumoLivroResponseDTO toResponseDTO(ResumoLivro resumoLivro);

    List<ResumoLivroResponseDTO> toResponseDTOList(List<ResumoLivro> resumoLivros);
}
