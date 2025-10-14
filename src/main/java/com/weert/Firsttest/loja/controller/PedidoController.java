package com.weert.Firsttest.loja.controller;

import com.weert.Firsttest.loja.model.Pedido;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.weert.Firsttest.loja.service.PedidoService;


import java.util.List;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {

    private final PedidoService emailService;
    private final PedidoService smsService;

    public PedidoController (
            @Qualifier("emailService") PedidoService emailService,
            @Qualifier("smsService") PedidoService smsService) {
     this.emailService = emailService;
     this.smsService = smsService;
    }
//Ler o Post do cliente e converte em JSON para o Service
    //POST - Criar
    @PostMapping
    public Pedido criarPedido(@RequestBody Pedido pedido,
                              @RequestParam(defaultValue = "email") String tipo) {
        return tipo.equalsIgnoreCase("sms")
                ? smsService.criarPedido(pedido)
                : emailService.criarPedido(pedido);
    }

    //GET Listar
    @GetMapping
    public List<Pedido> listarPedidos(@RequestParam(defaultValue = "email")String tipo) {
        return tipo.equalsIgnoreCase("sms")
                ? smsService.listarPedidos()
                : emailService.listarPedidos();
    }

    //GET Buscar
    @GetMapping("/{id}")
    public Pedido buscarPedido(@PathVariable int id,
                               @RequestParam(defaultValue = "email") String tipo) {
        return (tipo.equalsIgnoreCase("sms")
                ? smsService.buscarPedido(id)
                : emailService.buscarPedido(id))
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    //PUT Atualizar
    @PutMapping("/{id}")
    public Pedido atualizarPedido(@PathVariable int id,
                                  @RequestBody Pedido pedido,
                                  @RequestParam(defaultValue = "email") String tipo) {
        if tipo.equalsIgnoreCase("sms")
                ? smsService.atualizarPedido(id, pedido)
                : emailService.atualizarPedido(id, pedido);
    }

    //Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarPedido(@PathVariable int id,
                                        @RequestParam(defaultValue = "email") String tipo) {
        if (tipo.equalsIgnoreCase("sms")) {
            smsService.deletarPedido(id);
        } else {
            emailService.deletarPedido(id);
        }
        return ResponseEntity.ok("Pedido deletado com sucesso!");
    }
}