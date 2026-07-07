package br.ufrn.tads.provapw3unidade.domain.model;

import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Audited
@Getter
@Setter
@Entity
@Table(name="editora",
        indexes ={
        @Index(name="idx_editora_nome",columnList = "nome")
})
@SQLDelete(sql = "UPDATE editora SET deleted_at = CURRENT_TIMESTAMP where id=?")
@SQLRestriction("deleted_at is null")
public class Editora extends AbstractEntity {
    public Editora() {

    }
    public Editora(String cnpj, String nome) {
        this.cnpj = cnpj;
        this.nome = nome;
    }

    @Column(name="nome")
    private String nome;

    @Column(name="cnpj")
    private String cnpj;

    @EqualsAndHashCode.Exclude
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
