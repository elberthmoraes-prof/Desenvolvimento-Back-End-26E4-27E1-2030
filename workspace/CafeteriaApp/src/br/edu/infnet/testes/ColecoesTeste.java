package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.List;

import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class ColecoesTeste {

	public static void main(String[] args) {

		// ========================================
		// PEDIDOS CRIADOS
		// ========================================

		Pedido p1 = new PedidoPadrao("PED001", "Fulvio", 10, 20);
		p1.setPrioridade(Prioridade.PADRAO);

		Pedido p2 = new PedidoPadrao("PED002", "Lucas", 15, 10);
		p2.setPrioridade(Prioridade.LEVE);

		Pedido p3 = new PedidoExpresso("PED003", "Elberth", 5, 30);
		p3.setPrioridade(Prioridade.URGENTE);

		// ========================================
		// ARRAY - VETOR
		// ========================================

		System.out.println("=== ARRAY ===");

		Pedido[] pedidos = new Pedido[5];
		pedidos[0] = p1;
		pedidos[1] = p2;
		pedidos[2] = p3;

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

		listaPedidos.remove(p2);

		System.out.println("QUANTIDADE APÓS REMOÇÃO: " + listaPedidos.size());

		for(Pedido pedido : listaPedidos) {

			System.out.println("Pedido: " + pedido);
		}

		System.out.println();

		System.out.println("p2 continua existindo: " + p2);

		System.out.println("p2 continua no array: " + pedidos[1]);
	}
}