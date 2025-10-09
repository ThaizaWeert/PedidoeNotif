package com.weert.Firsttest.loja.notification;

import com.weert.Firsttest.loja.model.Pedido;
import org.springframework.stereotype.Component;
import com.weert.Firsttest.loja.model.Pedido;

@Component("smsNotificador")
public class SmsNotificador implements Notificador {
    @Override
    public void notificar(String mensagem) {
        System.out.println(" Enviando SMS:" + mensagem);
    }

    public void notificar(Pedido pedido) {
        System.out.println(" SMS: Pedido criado ->" + pedido.getDescricao());
    }
}
