package com.weert.Firsttest.loja.service;

import com.weert.Firsttest.loja.model.Pedido;
import java.util.List;
import java.util.Optional;

//Listar os métodos desse pedido
public interface PedidoService {

    Pedido criarPedido(Pedido pedido);
    List<Pedido> listarPedidos();
    Optional<Pedido> buscarPedido(int id);
    Pedido atualizarPedido(int id, Pedido pedido);
    void deletarPedido(int id);
}
