package br.ufrn.tads.provapw3unidade.domain.interfaces;

import br.ufrn.tads.provapw3unidade.domain.dto.AutorRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.AutorResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Autor;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AutorMapper {
    @Mapping(target = "livros", ignore = true)
    Autor toEntity(AutorRequestDTO dto);

    AutorResumoResponseDTO toResponseDTO(Autor autor);

    List<AutorResumoResponseDTO> toResponseDTOList(List<Autor> autores);
}
