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
import org.hibernate.envers.Audited;


@Audited
@EqualsAndHashCode
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="resumo_livro")
public class ResumoLivro extends AbstractEntity {
    private String texto;

    @OneToOne
    @JoinColumn(name="livro_id") //relacionamento da fk sempre na tabela mais fraca
    private Livro livro;
}
