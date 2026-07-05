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
import java.util.UUID;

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
    public ResponseEntity<EntityModel<EditoraResumoResponseDTO>> criar(
            @Valid @RequestBody EditoraRequestDTO dto) {
        EditoraResumoResponseDTO criado = editoraService.criar(dto);
        URI location = URI.create("/editoras/" + criado.id());
        return ResponseEntity.created(location).body(editoraAssembler.toModel(criado));
    }

    @GetMapping("/{id}")
    public EntityModel<EditoraResumoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return editoraAssembler.toModel(editoraService.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<EditoraResumoResponseDTO>> listar() {
        List<EntityModel<EditoraResumoResponseDTO>> editoras = editoraService.listar()
                .stream()
                .map(editoraAssembler::toModel)
                .toList();

        return CollectionModel.of(editoras)
                .add(linkTo(methodOn(EditoraController.class).listar())
                        .withSelfRel());
    }

    @PutMapping("/{id}")
    public EntityModel<EditoraResumoResponseDTO> atualizar(
            @PathVariable UUID id,
            @Valid @RequestBody EditoraRequestDTO dto) {
        return editoraAssembler.toModel(editoraService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        editoraService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
