package br.com.superdev;

public class CalculadoraPedido {

    public double calcularSubtotal(double precoUnitario, int quantidade){
        double subtotal = precoUnitario * quantidade;
        return Math.round(subtotal * 100) / 100.0;
    }
}
