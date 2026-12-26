package com.exemplo.reembolso.aprovacao;

import java.math.BigDecimal;
import com.exemplo.reembolso.model.Reembolso;
import com.exemplo.reembolso.model.Resultado;

/** Chain of Responsibility: aprova se estiver na sua alçada, senão repassa. */
public abstract class Aprovador {
    private final Aprovador proximo;

    protected Aprovador(Aprovador proximo) {
        this.proximo = proximo;
    }

    public Resultado analisar(Reembolso r) {
        if (r.valor().compareTo(limite()) <= 0) {
            return new Resultado(true, "Aprovado por " + cargo());
        }
        if (proximo == null) {
            return new Resultado(false, "Valor acima de todas as alçadas");
        }
        return proximo.analisar(r);
    }

    protected abstract BigDecimal limite();

    protected abstract String cargo();
}
