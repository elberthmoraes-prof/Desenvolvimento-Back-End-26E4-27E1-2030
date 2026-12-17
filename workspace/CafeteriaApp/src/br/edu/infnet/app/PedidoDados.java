package br.edu.infnet.app;

public record PedidoDados(
			String tipo,
			String codigo,
			String cliente,
			int quantidade,
			double valor,
			Prioridade prioridade,
			double taxaUrgencia
		) {
}
