package com.weert.Firsttest.loja.service;

import com.weert.Firsttest.loja.model.Pedido;
import com.weert.Firsttest.loja.notification.Notificador;
import com.weert.Firsttest.loja.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final Notificador notificador;//Injeção de dependência (SOLID)
    private final PedidoRepository repository;

    public PedidoService(Notificador notificador, PedidoRepository repository) {
        this.notificador = notificador;
        this.repository = repository;
    }

    //Post -> Cria
    public Pedido criarPedido(Pedido pedido) {
        Pedido salvo = repository.salvar(pedido);
        notificador.notificar("Novo pedido:" + pedido.getDescricao());
        return salvo;
    }

    //GET -> Listar
    public List<Pedido> criarPedidos(){
        return repository.buscarTodos();
    }

    //GET -> Buscar por Id
    public List<Pedido> buscarPedidos(){
        return repository.buscarPorId(id);
    }

    //PUT -> Atualizar
    public Pedido atualizarPedido(int id, Pedido pedido) {
        Pedido atualizado = repository.atualizar(id, pedido);
        notificador.notificar("Pedido atualizado:" + pedido.getDescricao());
        return atualizado;
    }

    //DELETE -> Deletar
    public void deletarPedido(int id) {
        repository.deletar(id);
        notificador.notificar("Pedido deletado: ID" + id);
    }
}
