package com.ecommerce.checkout.patterns.creational;

import com.ecommerce.checkout.model.Item;
import com.ecommerce.checkout.model.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {
    private final String clienteEmail;
    private final List<Item> itens = new ArrayList<>();
    private String enderecoEntrega;
    private double descontoPercentual = 0.0;
    private String observacao = "";

    public PedidoBuilder(String clienteEmail) {
        if (clienteEmail == null || !clienteEmail.contains("@")) {
            throw new IllegalArgumentException("E-mail do cliente inválido.");
        }
        this.clienteEmail = clienteEmail;
    }

    public PedidoBuilder adicionarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        this.itens.add(item);
        return this;
    }

    public PedidoBuilder comEnderecoEntrega(String endereco) {
        this.enderecoEntrega = endereco;
        return this;
    }

    public PedidoBuilder comDesconto(double percentual) {
        if (percentual < 0 || percentual > 50) {
            throw new IllegalArgumentException("O desconto deve estar entre 0% e 50%.");
        }
        this.descontoPercentual = percentual;
        return this;
    }

    public PedidoBuilder comObservacao(String observacao) {
        this.observacao = observacao;
        return this;
    }

    public Pedido build() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Não é possível finalizar a construção de um pedido sem itens.");
        }
        return new Pedido(clienteEmail, itens, enderecoEntrega, descontoPercentual, observacao);
    }
}