package sicredi.desafio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sicredi.desafio.dto.CreditoRequest;
import sicredi.desafio.dto.CreditoResponse;
import sicredi.desafio.service.CreditoService;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/creditos")
public class CreditoController {

    private final CreditoService creditoService;

    @Autowired
    public CreditoController(CreditoService creditoService) {
        this.creditoService = creditoService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> contratar(@RequestBody CreditoRequest request) {
        String idOperacao = creditoService.contratarCredito(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Collections.singletonMap("idOperacaoCredito", idOperacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditoResponse> consultar(@PathVariable String id) {
        CreditoResponse response = creditoService.consultarOperacao(id);
        return ResponseEntity.ok(response);
    }
}