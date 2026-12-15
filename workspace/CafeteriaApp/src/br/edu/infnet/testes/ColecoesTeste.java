package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class ColecoesTeste {

	public static void main(String[] args) {
		
		Map<Prioridade, Integer> quantidadePorPrioridade = new HashMap<Prioridade, Integer>();
		
		//PADRAO = 2
		//LEVE = 1
		//URGENTE = 1

		// ========================================
		// PEDIDOS CRIADOS
		// ========================================

		Pedido p1 = new PedidoPadrao("PED001", "Fulvio", 10, 20);
		p1.setPrioridade(Prioridade.PADRAO);

		Pedido p2 = new PedidoPadrao("PED002", "Lucas", 15, 10);
		p2.setPrioridade(Prioridade.LEVE);

		Pedido p3 = new PedidoExpresso("PED003", "Elberth", 5, 30);
		p3.setPrioridade(Prioridade.URGENTE);

		Pedido p4 = new PedidoExpresso("PED004", "Allyson", 20, 5);
		p4.setPrioridade(Prioridade.URGENTE);

		// ========================================
		// ARRAY - VETOR
		// ========================================

		System.out.println("=== ARRAY ===");

		Pedido[] pedidos = new Pedido[5];
		pedidos[0] = p1;
		pedidos[1] = p2;
		pedidos[2] = p3;
		pedidos[3] = p4;

		System.out.println("QUANTIDADE DE POSIÇÕES: " + pedidos.length);

		for(Pedido pedido : pedidos) {

			System.out.println("Pedido - array: " + pedido);
		}

		// ========================================
		// ARRAYLIST
		// ========================================

		System.out.println();
		System.out.println("=== ARRAYLIST ===");

		List<Pedido> listaPedidos = new ArrayList<>();
		listaPedidos.add(p1);
		listaPedidos.add(p2);
		listaPedidos.add(p3);
		listaPedidos.add(p4);

		System.out.println("QUANTIDADE DE PEDIDOS: " + listaPedidos.size());

		for(Pedido pedido : listaPedidos) {

			System.out.println("Pedido - ArrayList: " + pedido);
		}

		// ========================================
		// REFERÊNCIAS DO MESMO OBJETO
		// ========================================

		System.out.println();
		System.out.println("=== REFERÊNCIA DE OBJETOS ===");

		p2.setCodigo("PED999");

		System.out.println("OBJETO p2: " + p2.getCodigo());

		System.out.println("OBJETO NO ARRAY: " + pedidos[1].getCodigo());

		System.out.println("OBJETO NO ARRAYLIST: " + listaPedidos.get(1).getCodigo());

		// p2, pedidos[1] e listaPedidos.get(1) apontam para o mesmo objeto.

		// ========================================
		// REMOVE
		// ========================================

		System.out.println();
		System.out.println("=== REMOVE ===");

		//listaPedidos.remove(p2);

		System.out.println("QUANTIDADE APÓS REMOÇÃO: " + listaPedidos.size());

		for(Pedido pedido : listaPedidos) {
			
			System.out.println("Pedido: " + pedido);

			Prioridade prioridade = pedido.getPrioridade();
			
			int qtde = quantidadePorPrioridade.getOrDefault(prioridade, 0);
			
			quantidadePorPrioridade.put(prioridade, qtde + 1);
		}
		
		System.out.println("QUANTIDADE POR PRIORIDADE");
		for(Map.Entry<Prioridade, Integer> item : quantidadePorPrioridade.entrySet()) {
			System.out.println(item.getKey() + " - " + item.getValue());
		}
		
		Prioridade aPrioridade = Prioridade.URGENTE;
		
		System.out.println("Quantos pedidos do tipo URGENTE? " + quantidadePorPrioridade.get(aPrioridade));

		System.out.println();

		System.out.println("p2 continua existindo: " + p2);

		System.out.println("p2 continua no array: " + pedidos[1]);
		
		int qtdeRetornada = contarPorPrioridade(listaPedidos, aPrioridade);
		
		System.out.println("Contador de Prioridade = " + qtdeRetornada);
	}
	
	private static int contarPorPrioridade(List<Pedido> pedidos, Prioridade priori) {
		
		int quantidade = 0;
		
		for(Pedido ped : pedidos) {
			if(ped.getPrioridade() == priori) {
				quantidade++;
			}
		}
		
		return quantidade;
	}
}