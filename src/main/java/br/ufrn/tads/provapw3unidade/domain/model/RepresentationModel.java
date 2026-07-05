package br.ufrn.tads.provapw3unidade.domain.model;

import org.springframework.hateoas.Link;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RepresentationModel<T extends RepresentationModel<? extends T>>{
    private final List<Link> links;
    public RepresentationModel() {
        this.links = new ArrayList();
    }
    public RepresentationModel(Link initialLink) {
        Assert.notNull(initialLink, "initialLink must not be null!");
        this.links = new ArrayList();
        this.links.add(initialLink);
    }
    public T add(Link link) {
        Assert.notNull(link, "Link must not be null!");
        this.links.add(link);
        return (T) this;
    }
    public T add(Iterable<Link> links) {
        Assert.notNull(links, "Given links must not be null!");
        links.forEach(this::add);
        return (T) this;
    }
    public T add(Link... links) {
        Assert.notNull(links, "Given links must not be null!");
        this.add((Iterable) Arrays.asList(links));
        return (T) this;
    }
}
