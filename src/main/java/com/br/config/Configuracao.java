package com.br.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configuracao {

    @Bean
    public String exemploBean() {
        return "Configuração ativa!";
    }
}
