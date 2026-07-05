package br.ufrn.tads.provapw3unidade.domain.interfaces;

import br.ufrn.tads.provapw3unidade.domain.dto.LivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(target = "editora", ignore = true)
    @Mapping(target = "autores", ignore = true)
    @Mapping(target = "resumoLivro", ignore = true)
    Livro toEntity(LivroRequestDTO dto);

    LivroResponseDTO toResponseDTO(Livro livro);

    List<LivroResponseDTO> toResponseDTOList(List<Livro> livros);
}
