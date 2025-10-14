package com.weert.Firsttest.loja.notification;

import com.weert.Firsttest.loja.model.Pedido;
import org.springframework.stereotype.Component;


@Component ("emailNotificador")
public class EmailNotificador implements Notificador {
    @Override
    public void notificar(String mensagem) {
        System.out.println("📩 Enviando e-mail:" + mensagem);
    }
//
    public void notificar(Pedido pedido) {
        System.out.println("📩 E-mail: Pedido criado ->" + pedido.getDescricao());
    }
}
