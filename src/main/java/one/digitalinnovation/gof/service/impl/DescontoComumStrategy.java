package one.digitalinnovation.gof.service.impl;

import org.springframework.stereotype.Service;

import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.service.DescontoStrategy;

@Service 
public class DescontoComumStrategy implements DescontoStrategy{

    @Override
    public double calcularDesconto(Cliente cliente, double valorCompra) {
       if (cliente.getPrimeiraCompra()) {
        cliente.setPrimeiraCompra(false);
        return valorCompra * 0.10; 
       }  
       else {
        return 0;
       }
    }

}
