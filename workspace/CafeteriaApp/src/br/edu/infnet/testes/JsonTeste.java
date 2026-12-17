package br.edu.infnet.testes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoDados;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class JsonTeste {

	private static ObjectMapper mapper = new ObjectMapper();

	public static void main(String[] args) {
		
		List<PedidoDados> dados = inicializacao();

		gerarJSON("pedidos.json", dados);

		for(Pedido p : lerJSON("pedidos.json")) {
			System.out.println("Pedido " + p.getCodigo());
		}
	}
	
	private static List<PedidoDados> inicializacao() {
		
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
		
		List<PedidoDados> dados = new ArrayList<PedidoDados>();
		
		String tipo = "Padrao";
		double taxaUrgencia = 0;
		
		for(Pedido pedido : listaPedidos) {
			
			if(pedido instanceof PedidoExpresso expresso) {
				tipo = "Expresso";
				taxaUrgencia = expresso.getTaxaUrgencia();
			}
			
			PedidoDados item = new PedidoDados(
					tipo, 
					pedido.getCodigo(), 
					pedido.getCliente(), 
					pedido.getQuantidade(), 
					pedido.getValor(), 
					pedido.getPrioridade(), 
					taxaUrgencia
				);
			
			dados.add(item);			
		}
		
		return dados;
	}
	
	private static void gerarJSON(String arquivo, List<PedidoDados> dados) {
		try {
			mapper.writerWithDefaultPrettyPrinter().writeValue(new File(arquivo), dados);
			System.out.println("JSON criado com sucesso!");
		} catch (Exception e) {
			System.err.println("Erro ao gravar o JSON: " + e.getMessage());
		}
	}
	
	private static List<Pedido> lerJSON(String arquivo) {
		
		List<Pedido> lista = new ArrayList<Pedido>();
		
		PedidoDados[] dadosCarregados = null;
		try {
			dadosCarregados = mapper.readValue(new File(arquivo), PedidoDados[].class);

			for(PedidoDados item : dadosCarregados) {
				System.out.println("- " + item);
				
				Pedido pedido = null;
				
				if("Padrao".equals(item.tipo())) {
					pedido = new PedidoPadrao(
							item.codigo(), 
							item.cliente(), 
							item.quantidade(), 
							item.valor()
						);
					pedido.setPrioridade(item.prioridade());
				} else {
					pedido = new PedidoExpresso(
							item.codigo(), 
							item.cliente(), 
							item.quantidade(), 
							item.valor(), 
							item.taxaUrgencia()
						);
					pedido.setPrioridade(item.prioridade());
				}
				
				lista.add(pedido);
			}
						
		} catch (Exception e) {
			System.err.println("Erro ao ler o JSON: " + e.getMessage());
		}
		
		return lista;		
	}
}
