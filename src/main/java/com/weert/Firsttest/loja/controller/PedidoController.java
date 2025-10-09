package com.weert.Firsttest.loja.controller;

import com.weert.Firsttest.loja.model.Pedido;
import com.weert.Firsttest.loja.notification.EmailNotificador;
import com.weert.Firsttest.loja.notification.SmsNotificador;
import com.weert.Firsttest.loja.repository.PedidoRepository;
import com.weert.Firsttest.loja.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {

    private final PedidoService emailService;
    private final PedidoService smsService;

    public PedidoController (EmailNotificador emailNotificador, SmsNotificador smsNotificador) = (
    PedidoService emailService,
    PedidoService smsService
    }

    //POST - Criar
    @PostMapping
    public Pedido criarPedido(@RequestBody Pedido pedido,
                              @RequestParam(defaultValue = "email") String tipo) {
        return tipo.equalsIgnoreCase("sms")
                ? smsService.criarPedidos(pedido)
                : emailService.criarPedido(pedido);
    }

    //GET Listar
    @GetMapping
    public Pedido List<Pedido> listarPedidos(){
        return emailService.listarPedidos();
    }

    //GET Buscar
    @GetMapping("/{id}")
    public Pedido buscarPedido(@PathVariable int id){
        return emailService.buscarPedidos(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    //PUT Atualizar
    @PutMapping("/{id}")
    public Pedido atualizarPedido(@PathVariable int id,
                                  @RequestBody Pedido pedido,
                                  @RequestParam(defaultValue = "email") String tipo) {
        return tipo.equalsIgnoreCase("sms")
                ? smsService.atualizarPedido(id, pedido)
                : emailService.atualizarPedido(id, pedido);
    }

    //Deletar
    @DeleteMapping("/{id}")
    public String deletarPedido(@PathVariable int id,
                                @RequestParam(defaultValue = "email") String tipo) {
        if (tipo.equalsIgnoreCase("sms")) smsService.deletarPedido(id);
        else emailService.deletarPedido(id);
        return "Pedido deletado com sucesso!";
    }
}