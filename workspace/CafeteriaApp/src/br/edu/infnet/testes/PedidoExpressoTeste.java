package br.edu.infnet.testes;

import br.edu.infnet.app.Devolucao;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Rastreavel;

public class PedidoExpressoTeste {

	public static void main(String[] args) {
		
		Rastreavel[] rastreaveis = new Rastreavel[5];
			
		Pedido[] pedidos = new Pedido[4];
		
		PedidoPadrao pedido = new PedidoPadrao();
		pedidos[0] = pedido;
		rastreaveis[0] = pedido;
		
		PedidoPadrao padrao = new PedidoPadrao("ABC1234", "Elberth", 10, 12);
		pedidos[1] = padrao;
		rastreaveis[1] = padrao;

		PedidoExpresso expresso = new PedidoExpresso("ABC1234", "Elberth", 10, 12);
		expresso.setTaxaUrgencia(12);
		pedidos[2] = expresso;
		rastreaveis[2] = expresso;

		PedidoExpresso expressinho = new PedidoExpresso("ZAZ9999", "Chaves", 6, 5, 10);
		pedidos[3] = expressinho;
		rastreaveis[3] = expressinho;

		Devolucao devolucao = new Devolucao("ABC1234");
		devolucao.impressao();
		rastreaveis[4] = devolucao;

		
		double somaCustoTotal = 0;
		
		for(Pedido p : pedidos) {
			
			double custoTotal = p.calcularCustoTotal();
			
			somaCustoTotal = somaCustoTotal + custoTotal;
			
			System.out.println("Custo Total: " + custoTotal); 
			p.impressao();
			System.out.println();
		}
		
		System.out.println("Soma do Custo Total = " + somaCustoTotal);
		System.out.println();
		
		System.out.println("#osRastreáveis");
		for(Rastreavel rastreavel : rastreaveis) {
			rastreavel.emitir();
			System.out.println("Status: " + rastreavel.obterStatus());
			System.out.println();
		}
	}
}