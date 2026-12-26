package com.exemplo.reembolso.aprovacao;

import java.math.BigDecimal;

public class Diretor extends Aprovador {
    public Diretor(Aprovador proximo) {
        super(proximo);
    }

    @Override
    protected BigDecimal limite() {
        return new BigDecimal("50000.00");
    }

    @Override
    protected String cargo() {
        return "Diretor";
    }
}
