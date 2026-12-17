package br.edu.infnet.app;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Pedido implements Rastreavel {
	private String codigo;
	private String cliente;
	private int quantidade;
	private double valor;
	private LocalDateTime dataCriacao;
	private Prioridade prioridade;
	private Endereco endereco;
	
	private static int totalPedidos;
	
	public Pedido() {
		cliente = "Cliente não informado";
		quantidade = 1;
		dataCriacao = LocalDateTime.now();
		prioridade = Prioridade.PADRAO;
		totalPedidos++;
	}
	
	public Pedido(String codigo) {
		this();
		this.codigo = codigo;		
	}
	
	public Pedido(String codigo, String cliente, int quantidade) {
		this(codigo);
		this.cliente = cliente;
		this.quantidade = quantidade;
	}
	
	public Pedido(String codigo, String cliente, int quantidade, double valor) {
		this(codigo, cliente, quantidade);
		this.valor = valor;
	}
	
	public abstract double calcularCustoTotal();
	
	public void processar() throws PedidoNaoProcessadoException {
		
		if(valor <= 0) {
			throw new PedidoNaoProcessadoException("Pedido " + codigo + " NÃO possui um valor válido!");
		}

		if(endereco == null) {
			throw new PedidoNaoProcessadoException("Pedido " + codigo + " NÃO possui um endereço válido!");
		}

		System.out.println("Pedido " + codigo + " foi processado com sucesso!");
	}
	
	public void impressao() {
		double custoTotal = calcularCustoTotal();
		
		System.out.printf(
			"%-10s %-19s %-9s %-23s %5d   R$ %7.2f   %s - R$ %7.2f%n",
			prioridade,
			getDataCriacao(),
			codigo,
			cliente,
			quantidade,
			valor,
			endereco,
			custoTotal
		);
	}
	
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	
	public String getCliente() {
		return cliente;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	
	public int getQuantidade() {
		return quantidade;
	}

	public void setValor(double valor) {
		
		if(valor <= 0) {
			totalPedidos--;
			throw new IllegalArgumentException("O valor do pedido deve ser maior que zero.");
		}
		
		this.valor = valor;
	}

	public void setPrioridade(Prioridade prioridade) {
		this.prioridade = prioridade;
	}
	
	public Prioridade getPrioridade() {
		return prioridade;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public double getValor() {
		return valor;	
	}
	
	public String getDataCriacao() {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		
		return dataCriacao.format(formatter);
	}
	
	public static int getTotalPedidos() {
		return totalPedidos;
	}
}