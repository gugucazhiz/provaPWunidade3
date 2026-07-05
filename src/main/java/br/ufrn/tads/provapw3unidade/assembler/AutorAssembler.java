package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.AutorController;
import br.ufrn.tads.provapw3unidade.domain.model.Autor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class AutorAssembler
        implements RepresentationModelAssembler<Autor, EntityModel<Autor>> {

    @Override
    public EntityModel<Autor> toModel(Autor autor) {

        return EntityModel.of(autor)
                .add(linkTo(methodOn(AutorController.class)
                        .buscarPorId(autor.getId())).withSelfRel())
                .add(linkTo(methodOn(AutorController.class)
                        .listar()).withRel("autores"));
    }
}
