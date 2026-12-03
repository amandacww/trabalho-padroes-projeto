package com.ecommerce.checkout.model;

public record Item(String nome, double preco, double pesoKg) {
    public Item {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do item não pode ser vazio.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço do item não pode ser negativo.");
        }
        if (pesoKg < 0) {
            throw new IllegalArgumentException("O peso do item não pode ser negativo.");
        }
    }
}