package com.exemplo.reembolso.facade;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.exemplo.reembolso.aprovacao.Aprovador;
import com.exemplo.reembolso.model.*;
import com.exemplo.reembolso.validacao.RegraValidacao;

/** Facade: um único ponto de entrada para validar e aprovar. */
@Service
public class ReembolsoFacade {
    private final Map<Categoria, RegraValidacao> regras;
    private final Aprovador cadeia;

    public ReembolsoFacade(List<RegraValidacao> regras, Aprovador cadeia) {
        this.regras = regras.stream()
                .collect(Collectors.toMap(RegraValidacao::categoria, Function.identity()));
        this.cadeia = cadeia;
    }

    public Resultado solicitar(Reembolso r) {
        return regras.get(r.categoria()).validar(r)
                .map(motivo -> new Resultado(false, motivo))
                .orElseGet(() -> cadeia.analisar(r));
    }
}
