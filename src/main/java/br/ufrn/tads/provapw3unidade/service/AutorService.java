package br.ufrn.tads.provapw3unidade.service;


import br.ufrn.tads.provapw3unidade.domain.dto.AutorRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.AutorResumoResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.interfaces.AutorMapper;
import br.ufrn.tads.provapw3unidade.domain.model.Autor;
import br.ufrn.tads.provapw3unidade.repository.AutorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AutorService {
    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public AutorService(AutorRepository autorRepository,
                        AutorMapper autorMapper) {
        this.autorRepository = autorRepository;
        this.autorMapper = autorMapper;
    }

    public AutorResumoResponseDTO criar(AutorRequestDTO dto) {
        Autor autor = autorMapper.toEntity(dto);
        autorRepository.save(autor);
        return autorMapper.toResponseDTO(autor);
    }

    public AutorResumoResponseDTO buscarPorId(UUID id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado: " + id));
        return autorMapper.toResponseDTO(autor);
    }

    public List<AutorResumoResponseDTO> listar() {
        return autorMapper.toResponseDTOList(autorRepository.findAll());
    }

    public AutorResumoResponseDTO atualizar(UUID id, AutorRequestDTO dto) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado: " + id));

        autor.setNome(dto.nome());
        autor.setNacionalidade(dto.nacionalidade());

        autorRepository.save(autor);
        return autorMapper.toResponseDTO(autor);
    }

    public void deletar(UUID id) {
        if (!autorRepository.existsById(id)) {
            throw new EntityNotFoundException("Autor não encontrado: " + id);
        }
        autorRepository.deleteById(id);
    }
}