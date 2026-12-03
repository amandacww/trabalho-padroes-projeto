package com.ecommerce.checkout.patterns.behavioral;

import com.ecommerce.checkout.model.Pedido;

public interface FreteStrategy {
    double calcular(Pedido pedido);
    String getNomeModalidade();
}