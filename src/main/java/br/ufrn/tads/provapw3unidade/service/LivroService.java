package br.ufrn.tads.provapw3unidade.service;

import br.ufrn.tads.provapw3unidade.domain.dto.LivroRequestDTO;
import br.ufrn.tads.provapw3unidade.domain.dto.LivroResponseDTO;
import br.ufrn.tads.provapw3unidade.domain.interfaces.LivroMapper;
import br.ufrn.tads.provapw3unidade.domain.model.Autor;
import br.ufrn.tads.provapw3unidade.domain.model.Editora;
import br.ufrn.tads.provapw3unidade.domain.model.Livro;
import br.ufrn.tads.provapw3unidade.domain.model.ResumoLivro;
import br.ufrn.tads.provapw3unidade.repository.AutorRepository;
import br.ufrn.tads.provapw3unidade.repository.EditoraRepository;
import br.ufrn.tads.provapw3unidade.repository.LivroRepository;
import br.ufrn.tads.provapw3unidade.repository.ResumoLivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;
    private final ResumoLivroRepository resumoLivroRepository;
    private final AutorRepository autorRepository;
    private final EditoraRepository editoraRepository;
    public LivroService(LivroRepository livroRepository,
                          LivroMapper livroMapper,
                        ResumoLivroRepository resumoLivroRepository,
                        AutorRepository autorRepository,
                        EditoraRepository editoraRepository){
        this.livroRepository = livroRepository;
        this.livroMapper = livroMapper;
        this.resumoLivroRepository = resumoLivroRepository;
        this.autorRepository = autorRepository;
        this.editoraRepository = editoraRepository;
    }

    public LivroResponseDTO associarAutor(UUID livroId, UUID autorId) {
        Livro livro = livroRepository.findById(livroId)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado: " + livroId));

        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado: " + autorId));

        if (livro.getAutores().contains(autor)) {
            throw new IllegalStateException("Autor já vinculado a este livro");
        }

        livro.addAutor(autor);
        livroRepository.save(livro);

        return livroMapper.toResponseDTO(livro);
    }

    public LivroResponseDTO criar(LivroRequestDTO dto) {
        Livro livro = livroMapper.toEntity(dto);
        livroRepository.save(livro);
        return livroMapper.toResponseDTO(livro);
    }

    public LivroResponseDTO buscarPorId(UUID id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrada: " + id));
        return livroMapper.toResponseDTO(livro);
    }

    public Page<LivroResponseDTO> listar(Pageable pageable) {
        return livroRepository.findAll(pageable)
                .map(livroMapper::toResponseDTO);
    }

    public LivroResponseDTO atualizar(UUID id, LivroRequestDTO dto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado: " + id));

        livro.setTitulo(dto.titulo());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
        if(dto.resumoId() != null){
            ResumoLivro resumoLivro = resumoLivroRepository.findById(dto.resumoId())
                    .orElseThrow(() -> new EntityNotFoundException("Resumo não encontrado: " + dto.resumoId()));
            livro.setResumoLivro(resumoLivro);
        }
        if(dto.autoresIds() != null){
            Set<Autor> autores = new HashSet<>(autorRepository.findAllById(dto.autoresIds()));
            if (autores.size() != dto.autoresIds().size()) {
                throw new EntityNotFoundException("Um ou mais autores não foram encontrados.");
            }
            livro.setAutores(autores);
        }
        if(dto.editoraId() != null){
            Editora editora = editoraRepository.findById(dto.editoraId())
                    .orElseThrow(() -> new EntityNotFoundException("Editora não encontrado: " + dto.editoraId()));
            livro.setEditora(editora);
        }


        livroRepository.save(livro);
        return livroMapper.toResponseDTO(livro);
    }

    public void deletar(UUID id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Livro não encontrada: " + id);
        }
        livroRepository.deleteById(id);
    }
}
