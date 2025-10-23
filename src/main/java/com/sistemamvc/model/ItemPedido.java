package com.sistemamvc.model;

public class ItemPedido {
    private int id;
    private Produto produto;
    private int quantidade;
    private double preco;

    public ItemPedido() {}

    public ItemPedido(int id, Produto produto, int quantidade, double preco) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public ItemPedido(int id, Produto produto, int quantidade) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = produto != null ? produto.getPreco() : 0.0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
        if (produto != null) {
            this.preco = produto.getPreco();
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getSubtotal() {
        return this.preco * this.quantidade;
    }
}
