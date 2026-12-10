package br.edu.infnet.app;

public class PedidoPadrao extends Pedido {

	public PedidoPadrao() {
		super();
	}

	public PedidoPadrao(String codigo) {
		super(codigo);
	}

	public PedidoPadrao(String codigo, String cliente, int quantidade) {
		super(codigo, cliente, quantidade);
	}

	public PedidoPadrao(String codigo, String cliente, int quantidade, double valor) {
		super(codigo, cliente, quantidade, valor);
	}

	@Override
	public double calcularCustoTotal() {
		return this.getValor();
	}

	@Override
	public String obterStatus() {
		return "Pedido padrão em andamento";
	}

	@Override
	public void emitir() {
		System.out.println("Pedido padrão " + this.getCodigo());
	}
}