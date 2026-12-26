package com.exemplo.reembolso.model;

import java.math.BigDecimal;
import java.util.Objects;

/** BigDecimal evita erros de arredondamento com dinheiro. */
public record Reembolso(String solicitante, Categoria categoria, BigDecimal valor,
                        boolean temComprovante, String justificativa) {
    public Reembolso {
        Objects.requireNonNull(solicitante, "solicitante");
        Objects.requireNonNull(categoria, "categoria");
        Objects.requireNonNull(valor, "valor");
        if (valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo");
        }
    }
}
