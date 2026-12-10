package br.edu.infnet.testes;

public class MatrizTeste {

	public static void main(String[] args) {

		String pedidoPerdido = "PED008";

		System.out.println("=== VETOR ===");

		String[] codigos = {"PED001", "PED002", "PED003", "PED004", "PED005", "PED006", "PED007", "PED008", "PED009", "PED010"};

		System.out.println();
		System.out.println("=== FOREACH ===");

		for(String codigo : codigos) {

			System.out.println(codigo);

			if(codigo.equals(pedidoPerdido)) {

				System.out.println("Achei o pedido: " + pedidoPerdido);
			}
		}

		System.out.println();
		System.out.println("=== FOR CRESCENTE ===");

		for(int c = 0; c < codigos.length; c++) {

			System.out.printf("[%d] = %s%n", c, codigos[c]);
		}

		System.out.println();
		System.out.println("=== FOR DECRESCENTE ===");

		for(int c = codigos.length - 1; c >= 0; c--) {

			System.out.printf("[%d] = %s%n", c, codigos[c]);
		}

		System.out.println();
		System.out.println("=== MATRIZ ===");

		String[][] armazenamento = {
				{"PED001", "PED002", "PED003"},
				{"PED004", "PED005", "PED006"},
				{"PED007", "PED008", "PED009", "PED010"}
		};

		for(int linha = 0; linha < armazenamento.length; linha++) {

			for(int coluna = 0; coluna < armazenamento[linha].length; coluna++) {

				System.out.printf("[%d][%d] = %s%n", linha, coluna, armazenamento[linha][coluna]);
			}
		}

		System.out.println();
		System.out.println("=== BUSCA BINÁRIA ===");

		localizarPedido(armazenamento, "PED001");

		localizarPedido(armazenamento, "PED008");

		localizarPedido(armazenamento, "PED999");
	}

	private static int buscaBinaria(String[] vetor, String item) {

		int inicio = 0;
		int fim = vetor.length - 1;

		while(inicio <= fim) {

			int meio = (inicio + fim) / 2;

			int comparacao = item.compareTo(vetor[meio]);

			if(comparacao == 0) {

				return meio;

			} else if(comparacao > 0) {

				inicio = meio + 1;

			} else {

				fim = meio - 1;
			}
		}

		return -1;
	}

	private static void localizarPedido(String[][] armazenamento, String codigo) {

		for(int linha = 0; linha < armazenamento.length; linha++) {

			int coluna = buscaBinaria( armazenamento[linha], codigo);

			if(coluna >= 0) {

				System.out.printf("%s encontrado em [%d][%d]%n", codigo, linha, coluna);

				return;
			}
		}

		System.out.println(codigo + " não encontrado.");
	}
}