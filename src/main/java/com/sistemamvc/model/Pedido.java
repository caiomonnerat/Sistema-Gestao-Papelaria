package com.sistemamvc.model;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ItemPedido> itens = new ArrayList<>();

    @Temporal(TemporalType.TIMESTAMP)
    private Date data;

    private String status;

    private double valorTotal;

    private String formaPagamento;

    public Pedido() {}

    public Pedido(int id, Usuario usuario, Date data, String status, double valorTotal, String formaPagamento) {
        this.id = id;
        this.usuario = usuario;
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
    public void setItens(List<ItemPedido> itens) { 
        this.itens.clear(); 
        if (itens != null) {
            for (ItemPedido item : itens) {
                adicionarItem(item);
            }
        }
    }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }

    public void adicionarItem(ItemPedido item) {
        if (item != null) {
            itens.add(item);
            item.setPedido(this);
        }
    }

    public void removerItem(ItemPedido item) {
        if (item != null) {
            itens.remove(item);
            item.setPedido(null);
        }
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", usuario=" + (usuario != null ? usuario.getNome() : "null") +
                ", data=" + data +
                ", status='" + status + '\'' +
                ", valorTotal=" + valorTotal +
                ", formaPagamento='" + formaPagamento + '\'' +
                ", itens=" + itens.size() +
                '}';
    }
}
