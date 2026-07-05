package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.LivroAssembler;
import br.ufrn.tads.provapw3unidade.assembler.LivroAssembler;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

public class ResumoLivroController {
    private final LivroAssembler livroAssembler;
    public ResumoLivroController(LivroAssembler livroAssembler){
        this.livroAssembler=livroAssembler;
    }


    @GetMapping("/{id}")
    public EntityModel<Livro> buscarPorId(@PathVariable Long id) {
        return livroAssembler.toModel(service.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<Livro>> listar() {

        List<EntityModel<Livro>> livros = service.listar()
                .stream()
                .map(livroAssembler::toModel)
                .toList();

        return CollectionModel.of(livros)
                .add(linkTo(methodOn(LivroController.class).listar())
                        .withSelfRel());
    }
}
