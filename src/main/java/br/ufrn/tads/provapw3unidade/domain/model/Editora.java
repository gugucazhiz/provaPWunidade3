package br.ufrn.tads.provapw3unidade.domain.model;

import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Audited
@EqualsAndHashCode
@Getter
@Setter
@Entity
@Table(name="editora",
        indexes ={
        @Index(name="idx_editora_nome",columnList = "nome")
})
public class Editora extends AbstractEntity {
    @Column(name="nome")
    private String nome;

    @Column(name="cnpj")
    private String cnpj;

    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "editora",fetch = FetchType.LAZY, orphanRemoval = true,
    cascade = CascadeType.ALL)
    private Set<Livro> livros = new HashSet<>();

    public void addLivro(Livro livro){
        this.livros.add(livro);
    }

    public void removeLivro(Livro livro){
        this.livros.remove(livro);
    }
}
