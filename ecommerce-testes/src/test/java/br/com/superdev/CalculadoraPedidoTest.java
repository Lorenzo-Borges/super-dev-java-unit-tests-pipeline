package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres(){

        // Arrange (Preparar): monta o cenário inicial. Aqui você cria variáveis, instancia objetos e configura mocks ou dados de entrada.
        CalculadoraPedido calculadora = new CalculadoraPedido();

        // Act (Agir): executa o que está sendo testado. Costuma ser a chamada de uma função, método ou ação e guardar o resultado.
        double subtotal = calculadora.calcularSubtotal(10.00, 3);

        // Assert (Verificar): confere se o resultado obtido bate com o esperado usando asserções do seu framework de testes.
        assertEquals(30.00, subtotal, 0.001);
    }
}
