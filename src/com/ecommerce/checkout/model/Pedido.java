package com.ecommerce.checkout.model;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Pedido {
    private final String id;
    private final String clienteEmail;
    private final List<Item> itens;
    private final String enderecoEntrega;
    private final double descontoPercentual;
    private final String observacao;
    private String status;

    public Pedido(String clienteEmail, List<Item> itens, String enderecoEntrega,
                  double descontoPercentual, String observacao) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.clienteEmail = clienteEmail;
        this.itens = Collections.unmodifiableList(itens);
        this.enderecoEntrega = enderecoEntrega;
        this.descontoPercentual = descontoPercentual;
        this.observacao = observacao;
        this.status = "CRIADO";
    }

    public double calcularSubtotal() {
        return itens.stream().mapToDouble(Item::preco).sum();
    }

    public double calcularPesoTotal() {
        return itens.stream().mapToDouble(Item::pesoKg).sum();
    }

    public double calcularTotalComDesconto() {
        double subtotal = calcularSubtotal();
        return subtotal - (subtotal * (descontoPercentual / 100.0));
    }

    public boolean isFisico() {
        return enderecoEntrega != null && !enderecoEntrega.isBlank();
    }

    public String getId() { return id; }
    public String getClienteEmail() { return clienteEmail; }
    public List<Item> getItens() { return itens; }
    public String getEnderecoEntrega() { return enderecoEntrega; }
    public double getDescontoPercentual() { return descontoPercentual; }
    public String getObservacao() { return observacao; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}