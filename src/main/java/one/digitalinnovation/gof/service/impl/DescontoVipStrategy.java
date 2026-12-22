package one.digitalinnovation.gof.service.impl;

import org.springframework.stereotype.Service;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.service.DescontoStrategy;

@Service 
public class DescontoVipStrategy implements DescontoStrategy{

    @Override
    public double calcularDesconto(Cliente cliente, double valorCompra) {
        return valorCompra * 0.05;
        //Aqui, para clientes VIP, aplicamos um valor de 5% em cima da compra.
   

    }
    
}
