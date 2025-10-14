package com.weert.Firsttest.loja.repository;

import org.springframework.stereotype.Repository;
import com.weert.Firsttest.loja.model.Pedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.List;

@Repository
public class PedidoRepository {

    private final Map<Integer, Pedido> pedidos = new HashMap<>();
    private int contador = 1;
//Pedido é salvo e atualizado com id
    //POST --> CRIAR
    public Pedido salvar(Pedido pedido) {
        pedido.setId(contador++);
        pedidos.put(pedido.getId(), pedido);
        return pedido;
    }

    //GET --> LISTAR
    public List<Pedido> buscarTodos() {
        return new ArrayList<>(pedidos.values());
    }

    //GET --> BUSCAR POR ID
    public Optional<Pedido> buscarPorId(int id) {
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
