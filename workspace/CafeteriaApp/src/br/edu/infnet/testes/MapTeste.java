package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapTeste {

	public static void main(String[] args) {

		Map<String, String> alunoPorCidade = new HashMap<>();
		alunoPorCidade.put("Paris", "Allyson Moura");
		alunoPorCidade.put("Tóquio", "Anderson Paulo");
		alunoPorCidade.put("Nova York", "Anderson Werle");
		alunoPorCidade.put("Londres", "Anna Souza");
		alunoPorCidade.put("Roma", "Arthur Garcia");
		alunoPorCidade.put("Sydney", "Bruna Oliveira");
		alunoPorCidade.put("Dubai", "Bruno Moreira");
		alunoPorCidade.put("Barcelona", "Carlos Ribeiro");
		alunoPorCidade.put("Amsterdam", "Carlos Souza");
		alunoPorCidade.put("Lisboa", "Carlos Ferreira");
		alunoPorCidade.put("Praga", "Carlos Souza");
		alunoPorCidade.put("Viena", "Cristiano Barreto");
		alunoPorCidade.put("Berlim", "Daniel Castro");
		alunoPorCidade.put("Madrid", "Daniel Cruz");
		alunoPorCidade.put("Atenas", "Davi Benjamim");
		alunoPorCidade.put("Cairo", "Deyvid Fernandes");
		alunoPorCidade.put("Istambul", "Elder Silva");
		alunoPorCidade.put("Bangkok", "Felipe Meira");
		alunoPorCidade.put("Singapura", "Felix Oliveira");
		alunoPorCidade.put("Hong Kong", "Fernando Rodrigues");
		alunoPorCidade.put("Seul", "Francisco Neto");
		alunoPorCidade.put("Pequim", "Fulvio Correa");
		alunoPorCidade.put("Xangai", "Gabriel Schwarzbold");
		alunoPorCidade.put("Mumbai", "Gabriel Nardes");
		alunoPorCidade.put("Delhi", "Geovanna Caputo");
		alunoPorCidade.put("Cidade do Cabo", "Gustavo Macena");
		alunoPorCidade.put("Marrakech", "Gustavo Trapp");
		alunoPorCidade.put("Buenos Aires", "Igor Nogueira");
		alunoPorCidade.put("Santiago", "Joao Silva");
		alunoPorCidade.put("Lima", "Joao Farah");
		alunoPorCidade.put("Cidade do México", "Kaique Lima");
		alunoPorCidade.put("Toronto", "Kelvin Melo");
		alunoPorCidade.put("Vancouver", "Larissa Oliveira");
		alunoPorCidade.put("Chicago", "Lorhan Neto");
		alunoPorCidade.put("Los Angeles", "Lucas Brusco");
		alunoPorCidade.put("San Francisco", "Lucas Maciel");
		alunoPorCidade.put("Miami", "Lucas Piccolotto");
		alunoPorCidade.put("Las Vegas", "Lucas Machado");
		alunoPorCidade.put("Honolulu", "Luigi Santos");
		alunoPorCidade.put("Rio de Janeiro", "Luisa Santos");
		alunoPorCidade.put("São Paulo", "Luis Merlo");
		alunoPorCidade.put("Salvador", "Luiz Fonseca");
		alunoPorCidade.put("Veneza", "Mateus Pereira");
		alunoPorCidade.put("Florença", "Mateus Silva");
		alunoPorCidade.put("Milão", "Matheus Fernandes");
		alunoPorCidade.put("Nápoles", "Murilo Pereira");
		alunoPorCidade.put("Dublin", "Paulo Queiroz");
		alunoPorCidade.put("Edimburgo", "Pedro Soares");
		alunoPorCidade.put("Copenhague", "Pietro Giraldi");
		alunoPorCidade.put("Estocolmo", "Quezia Cruz");
		alunoPorCidade.put("Oslo", "Rafael Silva");
		alunoPorCidade.put("Helsinque", "Raquel Corrêa");
		alunoPorCidade.put("Reykjavik", "Rodriggo Santos");
		alunoPorCidade.put("Bruxelas", "Rodrigo Carvalho");
		alunoPorCidade.put("Genebra", "Ruan Silva");
		alunoPorCidade.put("Zurique", "Sâmela Dias");
		alunoPorCidade.put("Moscou", "Samuel Costa");
		alunoPorCidade.put("Budapeste", "Thiago Carvalho");
		alunoPorCidade.put("Varsóvia", "Victor Miranda");
		alunoPorCidade.put("Munich", "Vitor Rabaioli");
		alunoPorCidade.put("Porto", "Wiliam Maia");

		// ========================================
		// TAMANHO
		// ========================================

		System.out.println("QUANTIDADE DE ALUNOS: " + alunoPorCidade.size());

		// ========================================
		// GET
		// ========================================

		System.out.println();

		System.out.println("Quem está em Paris? " + alunoPorCidade.get("Paris"));

		System.out.println("Quem está em Tóquio? " + alunoPorCidade.get("Tóquio"));

		// ========================================
		// GETORDEFAULT
		// ========================================

		System.out.println();

		System.out.println("Quem está em Niterói? " + alunoPorCidade.getOrDefault("Niterói", "Ninguém"));

		// ========================================
		// KEYSET
		// ========================================

		System.out.println();
		System.out.println("=== CIDADES ===");

		for(String cidade : alunoPorCidade.keySet()) {

			System.out.println("Cidade: " + cidade);
		}

		// ========================================
		// VALUES
		// ========================================

		System.out.println();
		System.out.println("=== ALUNOS ===");

		for(String aluno : alunoPorCidade.values()) {

			System.out.println("Aluno: " + aluno);
		}
		
		for(Map.Entry<String, String> item : alunoPorCidade.entrySet()) {
			System.out.println(item.getKey() + " - " + item.getValue());
		}

		// ========================================
		// MAP → LIST
		// ========================================

		List<String> alunos = new ArrayList<>(alunoPorCidade.values());

		// ========================================
		// COLLECTIONS.SORT
		// ========================================

		System.out.println();
		System.out.println("=== ALUNOS EM ORDEM ALFABÉTICA ===");

		Collections.sort(alunos);

		for(String aluno : alunos) {

			System.out.println("- " + aluno);
		}

		// ========================================
		// REMOVE
		// ========================================

		System.out.println();

		System.out.println("REMOVIDO DE PARIS: " + alunoPorCidade.remove("Paris"));

		System.out.println("QUEM ESTÁ EM PARIS AGORA? " + alunoPorCidade.getOrDefault("Paris", "Ninguém"));

		System.out.println("TAMANHO APÓS REMOÇÃO: " + alunoPorCidade.size());
	}
}