package com.exemplo.reembolso.validacao;

import java.util.Optional;
import com.exemplo.reembolso.model.Categoria;
import com.exemplo.reembolso.model.Reembolso;

/** Strategy: cada categoria implementa a sua regra. */
public interface RegraValidacao {
    Categoria categoria();

    /** Retorna o motivo da recusa, ou vazio se o pedido for válido. */
    Optional<String> validar(Reembolso reembolso);
}
