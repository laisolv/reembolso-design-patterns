package com.exemplo.reembolso.validacao;

import java.util.Optional;
import org.springframework.stereotype.Component;
import com.exemplo.reembolso.model.Categoria;
import com.exemplo.reembolso.model.Reembolso;

@Component
public class RegraEquipamento implements RegraValidacao {
    @Override
    public Categoria categoria() {
        return Categoria.EQUIPAMENTO;
    }

    @Override
    public Optional<String> validar(Reembolso r) {
        boolean semJustificativa = r.justificativa() == null || r.justificativa().isBlank();
        return semJustificativa ? Optional.of("Equipamento exige justificativa")
                : Optional.empty();
    }
}
