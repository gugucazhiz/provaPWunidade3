package br.ufrn.tads.provapw3unidade.controller;

import br.ufrn.tads.provapw3unidade.domain.dto.EditoraRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.service.EditoraService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/editoras")
public class EditoraController {
    private final EditoraService editoraService;

    public EditoraController(EditoraService editoraService){
        this.editoraService = editoraService;
    }


    @PostMapping
    public ResponseEntity<EditoraResumoResponseDTO> criar(
            @Valid @RequestBody EditoraRequestDTO dto){
            EditoraResumoResponseDTO criado = editoraService.criar(dto);
            URI location = URI.create("/editoras/"+criado.id());
            return ResponseEntity.created(location).body(criado);
    }
}
