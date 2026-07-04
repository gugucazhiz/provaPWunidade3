package br.ufrn.tads.provapw3unidade.repository;

import br.ufrn.tads.provapw3unidade.domain.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AutorRepository extends JpaRepository<Autor, UUID>{
}
