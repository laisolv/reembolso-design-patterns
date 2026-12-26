package com.exemplo.reembolso.validacao;

import java.math.BigDecimal;
import java.util.Optional;
import org.springframework.stereotype.Component;
import com.exemplo.reembolso.model.Categoria;
import com.exemplo.reembolso.model.Reembolso;

@Component
public class RegraAlimentacao implements RegraValidacao {
    private static final BigDecimal LIMITE = new BigDecimal("200.00");

    @Override
    public Categoria categoria() {
        return Categoria.ALIMENTACAO;
    }

    @Override
    public Optional<String> validar(Reembolso r) {
        return r.valor().compareTo(LIMITE) <= 0 ? Optional.empty()
                : Optional.of("Alimentação tem limite de R$ 200,00 por pedido");
    }
}
