package com.weert.Firsttest.loja.service;

import com.weert.Firsttest.loja.model.Pedido;
import com.weert.Firsttest.loja.notification.Notificador;
import com.weert.Firsttest.loja.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("emailService")
public class EmailService implements PedidoService {

    private final Notificador notificador;
    private final PedidoRepository pedidoRepository;

    public EmailService(@Qualifier("emailNotificador") Notificador notificador, PedidoRepository pedidoRepository) {
        this.notificador = notificador;
        this.pedidoRepository = pedidoRepository;
    }
//Detecta o pedido: Salva no Repository e Notifica ao Notificador
    @Override
    public Pedido criarPedido(Pedido pedido) {
        Pedido salvo = pedidoRepository.salvar(pedido);
        notificador.notificar(pedido.toString());
        return salvo;
    }

    @Override
    public List<Pedido> listarPedidos() {
        return pedidoRepository.buscarTodos();
    }

    @Override
    public Optional<Pedido> buscarPedido(int id) {
        return pedidoRepository.buscarPorId(id);
    }

    @Override
    public Pedido atualizarPedido(int id, Pedido pedido) {
        Pedido atualizado = pedidoRepository.atualizar(id, pedido);
        notificador.notificar("Pedido atualizado: " + pedido.getDescricao());
        return atualizado;
    }

    @Override
    public void deletarPedido(int id) {
        pedidoRepository.deletar(id);
        notificador.notificar("Pedido deletado: ID" + id);
    }
}
