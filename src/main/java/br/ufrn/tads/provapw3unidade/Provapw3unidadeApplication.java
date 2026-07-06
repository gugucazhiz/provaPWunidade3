package br.ufrn.tads.provapw3unidade;

import br.ufrn.tads.provapw3unidade.config.RsaKeyProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableConfigurationProperties(RsaKeyProperties.class)
public class Provapw3unidadeApplication {

    public static void main(String[] args) {
        SpringApplication.run(Provapw3unidadeApplication.class, args);
    }

}
