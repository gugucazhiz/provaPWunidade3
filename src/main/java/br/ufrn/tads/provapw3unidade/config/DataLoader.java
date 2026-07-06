package br.ufrn.tads.provapw3unidade.config;

import br.ufrn.tads.provapw3unidade.domain.model.Usuario;
import br.ufrn.tads.provapw3unidade.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Value("${server.custom.admin.password}")
    private String adminPass;

    @Bean
    CommandLineRunner initUsuario(UsuarioRepository usuarioRepository,
                                  PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.count() > 0) {
                return;
            }

            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode(adminPass));
            admin.setRole("ADMIN");

            usuarioRepository.save(admin);
        };
    }
}
