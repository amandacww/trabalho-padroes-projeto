package com.ecommerce.checkout.patterns.behavioral;

import com.ecommerce.checkout.model.Pedido;

public class FreteExpressoStrategy implements FreteStrategy {
    @Override
    public double calcular(Pedido pedido) {
        if (!pedido.isFisico()) {
            return 0.0;
        }
        return 35.0 + (pedido.calcularPesoTotal() * 6.0);
    }

    @Override
    public String getNomeModalidade() {
        return "Entrega Expressa (Sedex)";
    }
}