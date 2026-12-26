package com.exemplo.reembolso.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.exemplo.reembolso.aprovacao.*;

@Configuration
public class CadeiaConfig {
    @Bean
    Aprovador cadeiaDeAprovacao() {
        return new Gestor(new Gerente(new Diretor(null)));
    }
}
