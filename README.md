# Motor de Checkout - Padrões de Projeto

Implementação em Java de um fluxo de checkout de e-commerce aplicando padrões criacionais (`Builder`), estruturais (`Adapter`) e comportamentais (`Strategy`).

## Diagrama de Classes

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args) void
    }

    class CheckoutService {
        -EmissorNotaFiscal emissorNotaFiscal
        +CheckoutService(EmissorNotaFiscal)
        +processarCheckout(Pedido, FreteStrategy) void
    }

    class Item {
        <<record>>
        +String nome
        +double preco
        +double pesoKg
    }

    class Pedido {
        -String id
        -String clienteEmail
        -List~Item~ itens
        -String enderecoEntrega
        -double descontoPercentual
        -String observacao
        -String status
        +calcularSubtotal() double
        +calcularPesoTotal() double
        +calcularTotalComDesconto() double
        +isFisico() boolean
    }

    class PedidoBuilder {
        <<Builder>>
        -String clienteEmail
        -List~Item~ itens
        -String enderecoEntrega
        -double descontoPercentual
        -String observacao
        +PedidoBuilder(String)
        +adicionarItem(Item) PedidoBuilder
        +comEnderecoEntrega(String) PedidoBuilder
        +comDesconto(double) PedidoBuilder
        +comObservacao(String) PedidoBuilder
        +build() Pedido
    }

    class FreteStrategy {
        <<Strategy>>
        +calcular(Pedido) double
        +getNomeModalidade() String
    }

    class FretePadraoStrategy {
        +calcular(Pedido) double
        +getNomeModalidade() String
    }

    class FreteExpressoStrategy {
        +calcular(Pedido) double
        +getNomeModalidade() String
    }

    class EmissorNotaFiscal {
        <<Target>>
        +emitir(Pedido, double) String
    }

    class SefazNotaFiscalAdapter {
        <<Adapter>>
        -SefazLegacyApi legacyApi
        +SefazNotaFiscalAdapter(SefazLegacyApi)
        +emitir(Pedido, double) String
    }

    class SefazLegacyApi {
        <<Adaptee>>
        +transmitirXmlBruto(String, int) int
    }

    Main ..> PedidoBuilder
    Main ..> CheckoutService
    Pedido "1" *-- "1..*" Item
    PedidoBuilder ..> Pedido
    CheckoutService --> EmissorNotaFiscal
    CheckoutService ..> FreteStrategy
    FreteStrategy <|.. FretePadraoStrategy
    FreteStrategy <|.. FreteExpressoStrategy
    EmissorNotaFiscal <|.. SefazNotaFiscalAdapter
    SefazNotaFiscalAdapter --> SefazLegacyApi
```

## Para executar

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin com.ecommerce.checkout.Main
```
