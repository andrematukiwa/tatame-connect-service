package com.tatame.connect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode;

// A autenticacao e so por JWT; sem isso o Spring cria um usuario em memoria e
// escreve a senha dele no log a cada subida.
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
@EnableSpringDataWebSupport(pageSerializationMode = PageSerializationMode.VIA_DTO)
public class ConnectServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConnectServiceApplication.class, args);
    }
}
