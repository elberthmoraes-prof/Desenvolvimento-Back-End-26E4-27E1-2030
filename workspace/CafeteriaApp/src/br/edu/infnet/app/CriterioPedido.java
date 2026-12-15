package br.edu.infnet.app;

@FunctionalInterface
public interface CriterioPedido {

	boolean testar(Pedido a);
}