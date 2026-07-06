package br.ufrn.tads.provapw3unidade.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;
import br.ufrn.tads.provapw3unidade.security.SecurityRevisionListener;

@Entity
@RevisionEntity(SecurityRevisionListener.class)
@Table(name = "revinfo")
@Getter
@Setter
public class CustomRevisionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @RevisionNumber
    private Integer rev;

    @RevisionTimestamp
    private Long revtstmp;

    @Column(name = "username")
    private String username;
}
