package br.ufrn.tads.provapw3unidade.assembler;

import br.ufrn.tads.provapw3unidade.controller.ResumoLivroController;
import br.ufrn.tads.provapw3unidade.domain.model.ResumoLivro;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class ResumoLivroAssembler
        implements RepresentationModelAssembler<ResumoLivro, EntityModel<ResumoLivro>> {

    @Override
    public EntityModel<ResumoLivro> toModel(ResumoLivro resumo) {

        return EntityModel.of(resumo)
                .add(linkTo(methodOn(ResumoLivroController.class)
                        .buscarPorId(resumo.getId())).withSelfRel())
                .add(linkTo(methodOn(ResumoLivroController.class)
                        .listar()).withRel("resumos"));
    }
}