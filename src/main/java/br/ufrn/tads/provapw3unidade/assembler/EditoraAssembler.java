package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.EditoraController;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class EditoraAssembler
        implements RepresentationModelAssembler<Editora, EntityModel<Editora>> {

    @Override
    public EntityModel<Editora> toModel(Editora editora) {

        return EntityModel.of(editora)
                .add(linkTo(methodOn(EditoraController.class)
                        .buscarPorId(editora.getId())).withSelfRel())
                .add(linkTo(methodOn(EditoraController.class)
                        .listar()).withRel("editoras"));
    }
}
