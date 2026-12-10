package br.edu.infnet.app;

import java.io.FileWriter;
import java.io.IOException;

public class HistoricoArquivo {

	public static void registrar(String mensagem) {

		try (FileWriter escrita = new FileWriter("historico.txt", true)) {

			escrita.write(mensagem);
			escrita.write(System.lineSeparator());
			
		} catch (IOException e) {
			System.err.println("Erro ao gravar o histórico: " + e.getMessage());
		}
	}
}