package com.exemplo.reembolso;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.exemplo.reembolso.facade.ReembolsoFacade;
import com.exemplo.reembolso.model.*;

@SpringBootTest
class ReembolsoTest {
    @Autowired
    private ReembolsoFacade facade;

    @Test
    void aplicaRegrasEAlcadas() {
        verificar(Categoria.VIAGEM, "500.00", true, null, "Aprovado por Gestor");
        verificar(Categoria.VIAGEM, "500.01", true, null, "Aprovado por Gerente");
        verificar(Categoria.VIAGEM, "5000.00", true, null, "Aprovado por Gerente");
        verificar(Categoria.VIAGEM, "5000.01", true, null, "Aprovado por Diretor");
        verificar(Categoria.VIAGEM, "50000.01", true, null, "Valor acima de todas as alçadas");
        verificar(Categoria.VIAGEM, "10.00", false, null, "Viagem exige comprovante");
        verificar(Categoria.ALIMENTACAO, "200.01", true, null,
                "Alimentação tem limite de R$ 200,00 por pedido");
        verificar(Categoria.EQUIPAMENTO, "100.00", true, " ", "Equipamento exige justificativa");
        verificar(Categoria.HOSPEDAGEM, "300.00", false, null, "Hospedagem exige comprovante");
    }

    private void verificar(Categoria c, String valor, boolean comprovante,
                           String justificativa, String esperado) {
        var pedido = new Reembolso("Teste", c, new BigDecimal(valor), comprovante, justificativa);
        assertEquals(esperado, facade.solicitar(pedido).mensagem());
    }
}
