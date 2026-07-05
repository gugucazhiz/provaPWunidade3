package br.ufrn.tads.provapw3unidade.service;

import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.ResumoLivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.interfaces.ResumoMapper;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import br.ufrn.tads.provapw3unidade.domain.model.ResumoLivro;
import br.ufrn.tads.provapw3unidade.repository.LivroRepository;
import br.ufrn.tads.provapw3unidade.repository.ResumoLivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ResumoLivroService {
    private final ResumoLivroRepository resumoLivroRepository;
    private final LivroRepository livroRepository;
    private final ResumoMapper resumoMapper;

    public ResumoLivroService(ResumoLivroRepository resumoLivroRepository,
                              LivroRepository livroRepository,
                              ResumoMapper resumoMapper) {
        this.resumoLivroRepository = resumoLivroRepository;
        this.livroRepository = livroRepository;
        this.resumoMapper = resumoMapper;
    }

    public ResumoLivroResponseDTO criar(ResumoLivroRequestDTO dto) {
        Livro livro = livroRepository.findById(dto.livroId())
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado: " + dto.livroId()));

        ResumoLivro resumo = resumoMapper.toEntity(dto);
        resumo.setLivro(livro);

        resumoLivroRepository.save(resumo);
        return resumoMapper.toResponseDTO(resumo);
    }

    public ResumoLivroResponseDTO buscarPorId(UUID id) {
        ResumoLivro resumo = resumoLivroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Resumo não encontrado: " + id));
        return resumoMapper.toResponseDTO(resumo);
    }

    public List<ResumoLivroResponseDTO> listar() {
        return resumoMapper.toResponseDTOList(resumoLivroRepository.findAll());
    }

    public ResumoLivroResponseDTO atualizar(UUID id, ResumoLivroRequestDTO dto) {
        ResumoLivro resumo = resumoLivroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Resumo não encontrado: " + id));

        resumo.setTexto(dto.texto());

        if (dto.livroId() != null && (resumo.getLivro() == null
                || !dto.livroId().equals(resumo.getLivro().getId()))) {
            Livro livro = livroRepository.findById(dto.livroId())
                    .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado: " + dto.livroId()));
            resumo.setLivro(livro);
        }

        resumoLivroRepository.save(resumo);
        return resumoMapper.toResponseDTO(resumo);
    }

    public void deletar(UUID id) {
        if (!resumoLivroRepository.existsById(id)) {
            throw new EntityNotFoundException("Resumo não encontrado: " + id);
        }
        resumoLivroRepository.deleteById(id);
    }
}