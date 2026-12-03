package com.ecommerce.checkout.patterns.structural;

import com.ecommerce.checkout.model.Pedido;

public interface EmissorNotaFiscal {
    String emitir(Pedido pedido, double valorFinal);
}