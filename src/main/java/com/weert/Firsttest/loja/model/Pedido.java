package com.weert.Firsttest.loja.model;

import lombok.Getter;

public class Pedido {

    private Integer id; //  novo campo
    private String descricao;
    private double valor;

    public Pedido(){}

    public Pedido(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor;}

}
