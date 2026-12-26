package com.exemplo.reembolso.web;

import org.springframework.web.bind.annotation.*;
import com.exemplo.reembolso.facade.ReembolsoFacade;
import com.exemplo.reembolso.model.*;

@RestController
@RequestMapping("/reembolsos")
public class ReembolsoController {
    private final ReembolsoFacade facade;

    public ReembolsoController(ReembolsoFacade facade) {
        this.facade = facade;
    }

    @PostMapping
    public Resultado solicitar(@RequestBody Reembolso reembolso) {
        return facade.solicitar(reembolso);
    }
}
