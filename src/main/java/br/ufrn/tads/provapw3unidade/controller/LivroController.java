package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.assembler.LivroAssembler;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroResponseDTO;
import br.ufrn.tads.provapw3unidade.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final LivroService livroService;
    private final LivroAssembler livroAssembler;
    private final PagedResourcesAssembler<LivroResponseDTO> pagedResourcesAssembler;

    public LivroController(LivroService livroService,
                             LivroAssembler livroAssembler,
                           PagedResourcesAssembler<LivroResponseDTO> pagedResourcesAssembler){
        this.livroService = livroService;
        this.livroAssembler = livroAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }

    @PostMapping
    public ResponseEntity<EntityModel<LivroResponseDTO>> criar(
            @Valid @RequestBody LivroRequestDTO dto) {
        LivroResponseDTO criado = livroService.criar(dto);
        URI location = URI.create("/livros/" + criado.id());
        return ResponseEntity.created(location).body(livroAssembler.toModel(criado));
    }

    @PostMapping("/{livroId}/autores/{autorId}")
    public EntityModel<LivroResponseDTO> associarAutor(
            @PathVariable UUID livroId,
            @PathVariable UUID autorId) {
        return livroAssembler.toModel(livroService.associarAutor(livroId, autorId));
    }

    @GetMapping("/{id}")
    public EntityModel<LivroResponseDTO> buscarPorId(@PathVariable UUID id) {
        return livroAssembler.toModel(livroService.buscarPorId(id));
    }

    @GetMapping
    public PagedModel<EntityModel<LivroResponseDTO>> listar(
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {

        Page<LivroResponseDTO> page = livroService.listar(pageable);
        return pagedResourcesAssembler.toModel(page, livroAssembler);
    }

    @PutMapping("/{id}")
    public EntityModel<LivroResponseDTO> atualizar(
            @PathVariable UUID id,
            @Valid @RequestBody LivroRequestDTO dto) {
        return livroAssembler.toModel(livroService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
