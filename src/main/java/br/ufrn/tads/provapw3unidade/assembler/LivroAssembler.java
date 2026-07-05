package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.LivroController;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class LivroAssembler
        implements RepresentationModelAssembler<Livro, EntityModel<Livro>> {

    @Override
    public EntityModel<Livro> toModel(Livro livro) {

        return EntityModel.of(livro)
                .add(linkTo(methodOn(LivroController.class)
                        .buscarPorId(livro.getId())).withSelfRel())
                .add(linkTo(methodOn(LivroController.class)
                        .listar()).withRel("livros"));
    }
}
