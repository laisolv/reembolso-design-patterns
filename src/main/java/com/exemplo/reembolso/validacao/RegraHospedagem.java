package com.exemplo.reembolso.validacao;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.exemplo.reembolso.model.Categoria;
import com.exemplo.reembolso.model.Reembolso;

@Component
public class RegraHospedagem implements RegraValidacao {

    @Override
    public Categoria categoria() {
        return Categoria.HOSPEDAGEM;
    }

    @Override
    public Optional<String> validar(Reembolso r) {
        return r.temComprovante()
                ? Optional.empty()
                : Optional.of("Hospedagem exige comprovante");
    }
}