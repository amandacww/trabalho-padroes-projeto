package com.ecommerce.checkout.patterns.structural;

// Simula uma API legada ou de terceiros cuja assinatura não podemos alterar
public class SefazLegacyApi {
    public int transmitirXmlBruto(String xmlPayload, int codigoOperacao) {
        System.out.println("   [SEFAZ LEGACY] Transmitindo XML bruto: " + xmlPayload);
        return 200199; // Código numérico legado representando autorização
    }
}