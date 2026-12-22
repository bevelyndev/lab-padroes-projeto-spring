package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Cliente;

public interface DescontoStrategy {
    double calcularDesconto (Cliente cliente, double valorCompra);
//Criando a interface com o método calcularDesconto.
}
