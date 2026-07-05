package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.AutorAssembler;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

public class AutorController {

    private final AutorAssembler autorAssembler;
    public AutorController(AutorAssembler autorAssembler){
        this.autorAssembler=autorAssembler;
    }


    @GetMapping("/{id}")
    public EntityModel<Livro> buscarPorId(@PathVariable Long id) {
        return autorAssembler.toModel(service.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<Livro>> listar() {

        List<EntityModel<Livro>> livros = service.listar()
                .stream()
                .map(autorAssembler::toModel)
                .toList();

        return CollectionModel.of(livros)
                .add(linkTo(methodOn(LivroController.class).listar())
                        .withSelfRel());
    }
}
