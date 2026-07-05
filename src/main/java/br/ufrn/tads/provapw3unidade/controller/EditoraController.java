package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.EditoraAssembler;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import br.ufrn.tads.provapw3unidade.service.EditoraService;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/editoras")
public class EditoraController {
    private final EditoraService editoraService;
    private final EditoraAssembler editoraAssembler;

    public EditoraController(EditoraService editoraService,
                             EditoraAssembler editoraAssembler){
        this.editoraService = editoraService;
        this.editoraAssembler = editoraAssembler;
    }


    @PostMapping
    public ResponseEntity<EditoraResumoResponseDTO> criar(
            @Valid @RequestBody EditoraRequestDTO dto){
            EditoraResumoResponseDTO criado = editoraService.criar(dto);
            URI location = URI.create("/editoras/"+criado.id());
            return ResponseEntity.created(location).body(criado);
    }
    @GetMapping("/{id}")
    public EntityModel<EditoraResumoResponseDTO> buscarPorId(@PathVariable Long id) {
        return editoraAssembler.toModel(service.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<Livro>> listar() {

        List<EntityModel<Livro>> livros = service.listar()
                .stream()
                .map(editoraAssembler::toModel)
                .toList();

        return CollectionModel.of(livros)
                .add(linkTo(methodOn(LivroController.class).listar())
                        .withSelfRel());
    }
}
