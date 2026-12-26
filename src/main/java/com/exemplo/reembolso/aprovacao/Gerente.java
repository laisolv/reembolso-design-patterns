package com.exemplo.reembolso.aprovacao;

import java.math.BigDecimal;

public class Gerente extends Aprovador {
    public Gerente(Aprovador proximo) {
        super(proximo);
    }

    @Override
    protected BigDecimal limite() {
        return new BigDecimal("5000.00");
    }

    @Override
    protected String cargo() {
        return "Gerente";
    }
}
