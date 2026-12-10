package br.edu.infnet.app;

public class Devolucao implements Rastreavel {

	private String codigo;
	
	public Devolucao(String codigo) {
		this.codigo = codigo;
	}
	
	public void impressao() {
		System.out.println("Devolução do pedido código " + codigo);
	}

	@Override
	public String obterStatus() {
		return "Devolução em trânsito: casa do cliente";
	}

	@Override
	public void emitir() {
		System.out.println("Devolução código " + codigo);
	}
}