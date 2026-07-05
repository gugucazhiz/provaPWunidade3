package br.ufrn.tads.provapw3unidade.service;

import br.ufrn.tads.provapw3unidade.domain.dto.EditoraRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.interfaces.EditoraMapper;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import br.ufrn.tads.provapw3unidade.repository.EditoraRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EditoraService {
    private final EditoraRepository editoraRepository;
    private final EditoraMapper editoraMapper;

    public EditoraService(EditoraRepository editoraRepository,
                          EditoraMapper editoraMapper){
        this.editoraRepository = editoraRepository;
        this.editoraMapper = editoraMapper;
    }

    public EditoraResumoResponseDTO criar(EditoraRequestDTO dto) {
        Editora editora = editoraMapper.toEntity(dto);
        editoraRepository.save(editora);
        return editoraMapper.toResponseDTO(editora);
    }

    public EditoraResumoResponseDTO buscarPorId(UUID id) {
        Editora editora = editoraRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada: " + id));
        return editoraMapper.toResponseDTO(editora);
    }

    public List<EditoraResumoResponseDTO> listar() {
        return editoraMapper.toResponseDTOList(editoraRepository.findAll());
    }

    public EditoraResumoResponseDTO atualizar(UUID id, EditoraRequestDTO dto) {
        Editora editora = editoraRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada: " + id));

        editora.setNome(dto.nome());
        editora.setCnpj(dto.cnpj());

        editoraRepository.save(editora);
        return editoraMapper.toResponseDTO(editora);
    }

    public void deletar(UUID id) {
        if (!editoraRepository.existsById(id)) {
            throw new EntityNotFoundException("Editora não encontrada: " + id);
        }
        editoraRepository.deleteById(id);
    }
}
