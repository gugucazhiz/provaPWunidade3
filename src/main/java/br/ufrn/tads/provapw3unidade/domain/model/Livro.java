package br.ufrn.tads.provapw3unidade.domain.model;

import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.envers.Audited;

import java.util.HashSet;
import java.util.Set;

@Audited
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="livro",
        indexes = {
                @Index(name ="idx_livro_titulo", columnList = "titulo"),
                @Index(name = "idx_livro_isbn", columnList = "isbn")
        })
//A tabela (livro) guarda os dados de verdade, na ordem em que foram inseridos (mais ou menos).
//O índice guarda apenas o valor da coluna indexada (ex: isbn) + um "ponteiro"
//dizendo exatamente onde aquela linha está fisicamente guardada na tabela
//transforma o deleted em um update
@SQLDelete(sql = "UPDATE livro SET deleted_at = CURRENT_TIMESTAMP where id=?")
@SQLRestriction("deleted_at is null")
public class Livro extends AbstractEntity {
    @Column(name="titulo")
    private String titulo;

    @Column(name ="isbn")
    private String isbn;

    @Column(name="ano_publicacao")
    private Integer anoPublicacao;

    @EqualsAndHashCode.Exclude
    @OneToOne(mappedBy = "livro")//sendo mapeado pelo atributo livro na entidade filha
    private ResumoLivro resumoLivro;

    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(name="editora_id")
    private Editora editora;

    @EqualsAndHashCode.Exclude
    @ManyToMany
    @JoinTable(
            name= "autor_livro",
            joinColumns = @JoinColumn(name="livro_id"),
            inverseJoinColumns = @JoinColumn(name="autor_id")
    )
    private Set<Autor> autores = new HashSet<>();

    public void addAutor(Autor autor) {
        this.autores.add(autor);
        autor.getLivros().add(this);
    }

    public void removeAutor(Autor autor) {
        this.autores.remove(autor);
        autor.getLivros().remove(this);
    }
}
