package br.ufrn.tads.provapw3unidade.service;

import br.ufrn.tads.provapw3unidade.domain.dto.EditoraRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.EditoraResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import br.ufrn.tads.provapw3unidade.repository.EditoraRepository;
import org.springframework.stereotype.Service;

@Service
public class EditoraService {
    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository){
        this.editoraRepository = editoraRepository;
    }

    public EditoraResumoResponseDTO criar(EditoraRequestDTO dto){
        Editora editora = new Editora(dto.nome(),
                                    dto.cnpj());
        editoraRepository.save(editora);
        return EditoraResumoResponseDTO a;
    }
}
