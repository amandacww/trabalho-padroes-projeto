package com.ecommerce.checkout.patterns.behavioral;

import com.ecommerce.checkout.model.Pedido;

public class FretePadraoStrategy implements FreteStrategy {
    @Override
    public double calcular(Pedido pedido) {
        if (!pedido.isFisico()) {
            return 0.0;
        }
        return 15.0 + (pedido.calcularPesoTotal() * 2.5);
    }

    @Override
    public String getNomeModalidade() {
        return "Entrega Padrão (PAC)";
    }
}