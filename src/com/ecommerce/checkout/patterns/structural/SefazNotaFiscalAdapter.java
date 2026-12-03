package com.ecommerce.checkout.patterns.structural;

import com.ecommerce.checkout.model.Pedido;
import java.util.Locale;

public class SefazNotaFiscalAdapter implements EmissorNotaFiscal {
    private final SefazLegacyApi legacyApi;

    public SefazNotaFiscalAdapter(SefazLegacyApi legacyApi) {
        this.legacyApi = legacyApi;
    }

    @Override
    public String emitir(Pedido pedido, double valorFinal) {
        // Traduz o objeto moderno Pedido para o formato XML legado exigido pela API externa
        String xmlSimulado = String.format(
            Locale.US,
            "<nfe><pedido>%s</pedido><cliente>%s</cliente><total>%.2f</total></nfe>",
            pedido.getId(),
            pedido.getClienteEmail(),
            valorFinal
        );

        int protocoloNumerico = legacyApi.transmitirXmlBruto(xmlSimulado, 1);
        
        // Traduz o retorno numérico legado para um protocolo legível pelo nosso domínio
        return "NFE-PROT-" + protocoloNumerico;
    }
}