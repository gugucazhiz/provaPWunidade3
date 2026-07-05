package br.ufrn.tads.provapw3unidade.domain.interfaces;

import br.ufrn.tads.provapw3unidade.domain.dto.EditoraRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EditoraMapper {
    @Mapping(target = "livros", ignore = true)

    Editora toEntity(EditoraRequestDTO dto);

    EditoraResumoResponseDTO toResponseDTO(Editora editora);

    List<EditoraResumoResponseDTO> toResponseDTOList(List<Editora> editoras);
}
