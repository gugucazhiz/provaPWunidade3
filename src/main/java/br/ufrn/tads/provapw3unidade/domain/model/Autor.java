package br.ufrn.tads.provapw3unidade.domain.model;


import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Audited
@EqualsAndHashCode
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="autores")
public class Autor extends AbstractEntity{

    private String nome;

    private String nacionalidade;

    @ManyToMany(mappedBy = "autores")
    private Set<Livro> livros = new HashSet<>();
    //descobri fazendo o trabalho da classe Set e de como ela e muito mais eficiente,
    //para inserções,remoçoes e principalmente leitura(nao permite itens duplicados)
}
