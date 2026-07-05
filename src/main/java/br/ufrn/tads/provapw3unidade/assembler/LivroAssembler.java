package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.LivroController;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroResponseDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class LivroAssembler
        implements RepresentationModelAssembler<LivroResponseDTO, EntityModel<LivroResponseDTO>> {

    @Override
    public EntityModel<LivroResponseDTO> toModel(LivroResponseDTO dto) {
        return EntityModel.of(dto)
                .add(linkTo(methodOn(LivroController.class)
                        .buscarPorId(dto.id())).withSelfRel())
                .add(linkTo(methodOn(LivroController.class)
                        .listar(null)).withRel("livros"));
    }
}
