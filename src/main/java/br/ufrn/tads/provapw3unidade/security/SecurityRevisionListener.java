package br.ufrn.tads.provapw3unidade.security;

import br.ufrn.tads.provapw3unidade.domain.model.CustomRevisionEntity;
import org.hibernate.envers.RevisionListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityRevisionListener implements RevisionListener {

    private static final Logger LOG = LoggerFactory.getLogger(SecurityRevisionListener.class);

    @Override
    public void newRevision(Object revEntity) {
        CustomRevisionEntity revision = (CustomRevisionEntity) revEntity;
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            revision.setUsername(auth.getName());
            LOG.debug("Revision created by user: {}", auth.getName());
        }
    }
}
