package com.weert.Firsttest.loja.repository;

import org.springframework.stereotype.Repository;
import com.weert.Firsttest.loja.model.Pedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class PedidoRepository {

    private final Map<Integer, Pedido> pedidos = new HashMap<>();
    private int contador = 1;

    //POST --> CRIAR
    public Pedido salvar(Pedido pedido) {
        pedido.setId(contador++);
        pedidos.put(pedido.getId(), pedido);
        return pedido;
    }

    //GET --> LISTAR
    public List<Pedido> buscarPorId(int id) {
        return Optional.ofNullable(pedidos.get(id));
    }

    //GET --> BUSCAR POR ID
    public Optional<Pedido> bucarPorId(int id) {
        return Optional.ofNullable(pedidos.get(id));
    }

    //PUT --> ATUALIZAR
    public Pedido atualizar(int id, Pedido pedidoAtualizado) {
        pedidoAtualizado.setId(id);
        pedidos.put(id, pedidoAtualizado);
        return pedidoAtualizado;
    }

    //DELETE
    public void deletar(int id) {
        pedidos.remove(id);
    }
}
