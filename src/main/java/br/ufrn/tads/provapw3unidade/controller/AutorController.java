package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.AutorAssembler;
import br.ufrn.tads.provapw3unidade.domain.dto.AutorRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.AutorResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.service.AutorService;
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
@RequestMapping("/autores")
public class AutorController {
    private final AutorService autorService;
    private final AutorAssembler autorAssembler;

    public AutorController(AutorService autorService,
                           AutorAssembler autorAssembler) {
        this.autorService = autorService;
        this.autorAssembler = autorAssembler;
    }

    @PostMapping
    public ResponseEntity<EntityModel<AutorResumoResponseDTO>> criar(
            @Valid @RequestBody AutorRequestDTO dto) {
        AutorResumoResponseDTO criado = autorService.criar(dto);
        URI location = URI.create("/autores/" + criado.id());
        return ResponseEntity.created(location).body(autorAssembler.toModel(criado));
    }

    @GetMapping("/{id}")
    public EntityModel<AutorResumoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return autorAssembler.toModel(autorService.buscarPorId(id));
    }

    @GetMapping
    public CollectionModel<EntityModel<AutorResumoResponseDTO>> listar() {
        List<EntityModel<AutorResumoResponseDTO>> autores = autorService.listar()
                .stream()
                .map(autorAssembler::toModel)
                .toList();

        return CollectionModel.of(autores)
                .add(linkTo(methodOn(AutorController.class).listar())
                        .withSelfRel());
    }

    @PutMapping("/{id}")
    public EntityModel<AutorResumoResponseDTO> atualizar(
            @PathVariable UUID id,
            @Valid @RequestBody AutorRequestDTO dto) {
        return autorAssembler.toModel(autorService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        autorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
