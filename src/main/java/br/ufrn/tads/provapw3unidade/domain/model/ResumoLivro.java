package br.ufrn.tads.provapw3unidade.domain.model;

import br.ufrn.tads.provapw3unidade.domain.interfaces.AbstractEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.envers.Audited;


@Audited
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="resumo_livro")
@SQLDelete(sql = "UPDATE resumo_livro SET deleted_at = CURRENT_TIMESTAMP where id=?")
@SQLRestriction("deleted_at is null")
public class ResumoLivro extends AbstractEntity {
    private String texto;

    @EqualsAndHashCode.Exclude
    @OneToOne
    @JoinColumn(name="livro_id") //relacionamento da fk sempre na tabela mais fraca
    private Livro livro;
}
