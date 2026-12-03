package com.ecommerce.checkout;

import com.ecommerce.checkout.model.Item;
import com.ecommerce.checkout.model.Pedido;
import com.ecommerce.checkout.patterns.behavioral.FreteExpressoStrategy;
import com.ecommerce.checkout.patterns.behavioral.FretePadraoStrategy;
import com.ecommerce.checkout.patterns.creational.PedidoBuilder;
import com.ecommerce.checkout.patterns.structural.EmissorNotaFiscal;
import com.ecommerce.checkout.patterns.structural.SefazLegacyApi;
import com.ecommerce.checkout.patterns.structural.SefazNotaFiscalAdapter;
import com.ecommerce.checkout.service.CheckoutService;

public class Main {
    public static void main(String[] args) {
        // 1. Configuração da infraestrutura (Adapter encapsulando a API legada)
        SefazLegacyApi sefazLegada = new SefazLegacyApi();
        EmissorNotaFiscal emissorNf = new SefazNotaFiscalAdapter(sefazLegada);
        CheckoutService checkoutService = new CheckoutService(emissorNf);

        // 2. Cenário 1: Pedido físico complexo com desconto e frete expresso (Builder + Strategy + Adapter)
        Pedido pedidoFisico = new PedidoBuilder("amanda.costa@email.com")
                .adicionarItem(new Item("Teclado Mecânico", 350.00, 1.2))
                .adicionarItem(new Item("Mouse Sem Fio", 150.00, 0.3))
                .comEnderecoEntrega("Quadra 104 Sul, Palmas - TO")
                .comDesconto(10.0)
                .comObservacao("Entregar em horário comercial")
                .build();

        checkoutService.processarCheckout(pedidoFisico, new FreteExpressoStrategy());

        // 3. Cenário 2: Pedido digital (sem endereço, sem desconto, frete padrão zerado)
        Pedido pedidoDigital = new PedidoBuilder("cliente.digital@email.com")
                .adicionarItem(new Item("E-book Arquitetura de Software", 89.90, 0.0))
                .build();

        checkoutService.processarCheckout(pedidoDigital, new FretePadraoStrategy());

        // 4. Cenário 3: Demonstração da validação do Builder (impedindo pedido inválido)
        System.out.println("\n--- Testando validação de integridade do Builder ---");
        try {
            new PedidoBuilder("teste@email.com").build(); // Sem itens!
        } catch (IllegalStateException e) {
            System.out.println("Bloqueado com sucesso pelo Builder: " + e.getMessage());
        }
    }
}