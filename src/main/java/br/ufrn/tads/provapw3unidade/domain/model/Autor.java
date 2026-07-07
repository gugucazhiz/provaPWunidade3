package br.ufrn.tads.provapw3unidade.domain.model;


import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Audited
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="autores")
@SQLDelete(sql = "UPDATE autores SET deleted_at = CURRENT_TIMESTAMP where id=?")
@SQLRestriction("deleted_at is null")
public class Autor extends AbstractEntity{

    private String nome;

    private String nacionalidade;

    @EqualsAndHashCode.Exclude
    @ManyToMany(mappedBy = "autores")
    private Set<Livro> livros = new HashSet<>();
    //descobri fazendo o trabalho da classe Set e de como ela e muito mais eficiente,
    //para inserções,remoçoes e principalmente leitura(nao permite itens duplicados)
}
