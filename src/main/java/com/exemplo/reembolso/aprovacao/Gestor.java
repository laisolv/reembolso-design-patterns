package com.exemplo.reembolso.aprovacao;

import java.math.BigDecimal;

public class Gestor extends Aprovador {
    public Gestor(Aprovador proximo) {
        super(proximo);
    }

    @Override
    protected BigDecimal limite() {
        return new BigDecimal("500.00");
    }

    @Override
    protected String cargo() {
        return "Gestor";
    }
}
