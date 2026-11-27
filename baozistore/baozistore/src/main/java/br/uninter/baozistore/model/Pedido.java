package br.uninter.baozistore.model;

import jakarta.persistence.*;

@Entity
public class Pedido {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    Long id;

    Long idCliente;

    Long idProduto;

    Integer quantidade;

    public Pedido() {
    }

    public Pedido(Long id, Long idCliente, Long idProduto, Integer quantidade) {
        this.id = id;
        this.idCliente = idCliente;
        this.idProduto = idProduto;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
