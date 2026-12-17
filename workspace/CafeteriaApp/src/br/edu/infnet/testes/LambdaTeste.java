package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.List;

import br.edu.infnet.app.CriterioPedido;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class LambdaTeste {

	public static void main(String[] args) {
		
		Pedido p1 = new PedidoPadrao("PED001", "Fulvio", 10, 20);
		p1.setPrioridade(Prioridade.PADRAO);

		Pedido p2 = new PedidoPadrao("PED002", "Lucas", 15, 10);
		p2.setPrioridade(Prioridade.LEVE);

		Pedido p3 = new PedidoExpresso("PED003", "Elberth", 5, 30);
		p3.setPrioridade(Prioridade.URGENTE);

		Pedido p4 = new PedidoExpresso("PED004", "Allyson", 20, 5);
		p4.setPrioridade(Prioridade.URGENTE);

		List<Pedido> listaPedidos = new ArrayList<>();
		listaPedidos.add(p1);
		listaPedidos.add(p2);
		listaPedidos.add(p3);
		listaPedidos.add(p4);
		
		for(Pedido pedido : listaPedidos) {

			System.out.println("Pedido: " + pedido.getCodigo() + " | " + pedido.getPrioridade() + " | " + pedido.getValor() + " | " + pedido.getQuantidade());
		}
		
		List<Pedido> filtrados = new ArrayList<Pedido>();
		
		CriterioPedido urgente = pedido -> pedido.getPrioridade() == Prioridade.URGENTE;
		filtrados = filtrar(listaPedidos, urgente);
		for(Pedido p : filtrados) {
			System.out.println("URGENTE? " + p.getCodigo());
		}
		filtrados = novoFiltrar(listaPedidos, urgente);	
		for(Pedido p : filtrados) {
			System.out.println("NOVO URGENTE? " + p.getCodigo());
		}
		
		CriterioPedido valorCaro = pedido -> pedido.getValor() >= 30;
		filtrados = filtrar(listaPedidos, valorCaro);
		for(Pedido p : filtrados) {
			System.out.println("VALOR-CARO? " + p.getCodigo());
		}
		
		CriterioPedido poucaQuantidade = pedido -> pedido.getQuantidade() <= 10;
		filtrados = filtrar(listaPedidos, poucaQuantidade);
		for(Pedido p : filtrados) {
			System.out.println("POUCA-QTDE? " + p.getCodigo());
		}
		
		//FILTRAR PRIORIDADE PADRAO
		filtrar(listaPedidos, pedido -> pedido.getPrioridade() == Prioridade.PADRAO);
	}
	
	private static List<Pedido> novoFiltrar(List<Pedido> lista, CriterioPedido criterio){

		return lista.stream().filter(criterio::testar).toList();
	}
	
	private static List<Pedido> filtrar(List<Pedido> lista, CriterioPedido criterio){

		List<Pedido> resultado = new ArrayList<Pedido>();
		
		for(Pedido p : lista) {
			
			if(criterio.testar(p)) {
				resultado.add(p);
			}			
		}
		
		return resultado;
	}
}