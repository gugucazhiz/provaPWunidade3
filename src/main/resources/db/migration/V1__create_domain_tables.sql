CREATE TABLE editora (
    id UUID PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cnpj VARCHAR(18) NOT NULL,
    creation_date TIMESTAMP NOT NULL,
    modification_date TIMESTAMP NOT NULL
);

CREATE TABLE livro (
    id UUID PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    isbn VARCHAR(17) NOT NULL,
    ano_publicacao INTEGER NOT NULL,
    editora_id UUID,
    creation_date TIMESTAMP NOT NULL,
    modification_date TIMESTAMP NOT NULL,
    CONSTRAINT fk_livro_editora FOREIGN KEY (editora_id) REFERENCES editora(id)
);

CREATE TABLE resumo_livro (
    id UUID PRIMARY KEY,
    texto TEXT NOT NULL,
    livro_id UUID UNIQUE,
    creation_date TIMESTAMP NOT NULL,
    modification_date TIMESTAMP NOT NULL,
    CONSTRAINT fk_resumo_livro_livro FOREIGN KEY (livro_id) REFERENCES livro(id)
);

CREATE TABLE autores (
    id UUID PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    nacionalidade VARCHAR(100),
    creation_date TIMESTAMP NOT NULL,
    modification_date TIMESTAMP NOT NULL
);

CREATE TABLE autor_livro (
    livro_id UUID NOT NULL,
    autor_id UUID NOT NULL,
    PRIMARY KEY (livro_id, autor_id),
    CONSTRAINT fk_autor_livro_livro FOREIGN KEY (livro_id) REFERENCES livro(id),
    CONSTRAINT fk_autor_livro_autor FOREIGN KEY (autor_id) REFERENCES autores(id)
);
