package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.LivroAssembler;
import br.ufrn.tads.provapw3unidade.assembler.LivroAssembler;
import br.ufrn.tads.provapw3unidade.assembler.ResumoLivroAssembler;
import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import br.ufrn.tads.provapw3unidade.service.ResumoLivroService;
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
@RequestMapping("/resumos")
public class ResumoLivroController {
    private final ResumoLivroService resumoLivroService;
    private final ResumoLivroAssembler resumoLivroAssembler;

    public ResumoLivroController(ResumoLivroService resumoLivroService,
                                 ResumoLivroAssembler resumoLivroAssembler) {
        this.resumoLivroService = resumoLivroService;
        this.resumoLivroAssembler = resumoLivroAssembler;
    }

    @PostMapping
    public ResponseEntity<EntityModel<ResumoLivroResponseDTO>> criar(
            @Valid @RequestBody ResumoLivroRequestDTO dto) {
        ResumoLivroResponseDTO criado = resumoLivroService.criar(dto);
        URI location = URI.create("/resumos/" + criado.id());
        return ResponseEntity.created(location).body(resumoLivroAssembler.toModel(criado));
    }

    @GetMapping("/{id}")
    public EntityModel<ResumoLivroResponseDTO> buscarPorId(@PathVariable UUID id) {
        return resumoLivroAssembler.toModel(resumoLivroService.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<ResumoLivroResponseDTO>> listar() {
        List<EntityModel<ResumoLivroResponseDTO>> resumos = resumoLivroService.listar()
                .stream()
                .map(resumoLivroAssembler::toModel)
                .toList();

        return CollectionModel.of(resumos)
                .add(linkTo(methodOn(ResumoLivroController.class).listar())
                        .withSelfRel());
    }

    @PutMapping("/{id}")
    public EntityModel<ResumoLivroResponseDTO> atualizar(
            @PathVariable UUID id,
            @Valid @RequestBody ResumoLivroRequestDTO dto) {
        return resumoLivroAssembler.toModel(resumoLivroService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        resumoLivroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
