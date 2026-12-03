package com.ecommerce.checkout.service;

import com.ecommerce.checkout.model.Pedido;
import com.ecommerce.checkout.patterns.behavioral.FreteStrategy;
import com.ecommerce.checkout.patterns.structural.EmissorNotaFiscal;
import java.util.Locale;

public class CheckoutService {
    private final EmissorNotaFiscal emissorNotaFiscal;

    // Injeção de dependência via construtor: baixo acoplamento e facilidade para testes
    public CheckoutService(EmissorNotaFiscal emissorNotaFiscal) {
        this.emissorNotaFiscal = emissorNotaFiscal;
    }

    public void processarCheckout(Pedido pedido, FreteStrategy estrategiaFrete) {
        System.out.println("\n=======================================================");
        System.out.println("PROCESSANDO CHECKOUT - PEDIDO #" + pedido.getId());
        System.out.println("Cliente: " + pedido.getClienteEmail());
        System.out.println("Tipo: " + (pedido.isFisico() ? "Entrega Física (" + pedido.getEnderecoEntrega() + ")" : "Produto Digital"));
        if (!pedido.getObservacao().isBlank()) {
            System.out.println("Obs: " + pedido.getObservacao());
        }

        double subtotal = pedido.calcularSubtotal();
        double valorComDesconto = pedido.calcularTotalComDesconto();
        double valorFrete = estrategiaFrete.calcular(pedido);
        double valorFinal = valorComDesconto + valorFrete;

        System.out.printf(Locale.US, "Subtotal: R$ %.2f | Com Desconto (%.0f%%): R$ %.2f%n",
                subtotal, pedido.getDescontoPercentual(), valorComDesconto);
        System.out.printf(Locale.US, "Frete (%s): R$ %.2f | TOTAL FINAL: R$ %.2f%n",
                estrategiaFrete.getNomeModalidade(), valorFrete, valorFinal);

        // Uso do Adapter: o serviço não conhece a API legada da SEFAZ
        String protocoloNf = emissorNotaFiscal.emitir(pedido, valorFinal);

        pedido.setStatus("PAGO_E_FATURADO");
        System.out.println("Status: " + pedido.getStatus() + " | Protocolo NF: " + protocoloNf);
        System.out.println("=======================================================");
    }
}