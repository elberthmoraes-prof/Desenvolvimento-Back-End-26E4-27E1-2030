package br.edu.infnet.app;

public class PedidoExpresso extends Pedido {
	
	private double taxaUrgencia;

	public PedidoExpresso(String codigo, String cliente, int quantidade, double valor) {
		super(codigo, cliente, quantidade, valor);
	}

	public PedidoExpresso(String codigo, String cliente, int quantidade, double valor, double taxaUrgencia) {
		this(codigo, cliente, quantidade, valor);
		this.taxaUrgencia = taxaUrgencia;
	}
	
	public void setTaxaUrgencia(double taxaUrgencia) {
		this.taxaUrgencia = taxaUrgencia;
	}
	
	public double getTaxaUrgencia() {
		return taxaUrgencia;
	}

	@Override
	public double calcularCustoTotal() {
		return this.getValor() + taxaUrgencia;
	}

	@Override
	public String obterStatus() {

		return "Pedido expresso em processamento";
	}

	@Override
	public void emitir() {
		System.out.println("Pedido expresso com taxa de " + taxaUrgencia);
	}
}