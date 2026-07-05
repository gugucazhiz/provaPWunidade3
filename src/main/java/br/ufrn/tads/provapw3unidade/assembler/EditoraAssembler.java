package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.EditoraController;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class EditoraAssembler
        implements RepresentationModelAssembler<EditoraResumoResponseDTO, EntityModel<EditoraResumoResponseDTO>> {

    @Override
    public EntityModel<EditoraResumoResponseDTO> toModel(EditoraResumoResponseDTO dto) {
        return EntityModel.of(dto)
                .add(linkTo(methodOn(EditoraController.class)
                        .buscarPorId(dto.id())).withSelfRel())
                .add(linkTo(methodOn(EditoraController.class)
                        .listar()).withRel("editoras"));
    }
}
