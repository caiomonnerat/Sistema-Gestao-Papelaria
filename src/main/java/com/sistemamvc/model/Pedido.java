package com.sistemamvc.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Pedido {
    private int id;
    private Usuario usuario;
    private List<ItemPedido> itens;
    private Date data;
    private String status;
    private double valorTotal;
    private String formaPagamento;

    public Pedido() {
        itens = new ArrayList<>();
    }

    public Pedido(int id, Usuario usuario, Date data, String status, double valorTotal, String formaPagamento) {
        this.id = id;
        this.usuario = usuario;
        this.itens = new ArrayList<>();
        this.data = data;
        this.status = status;
        this.valorTotal = valorTotal;
        this.formaPagamento = formaPagamento;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }
}

