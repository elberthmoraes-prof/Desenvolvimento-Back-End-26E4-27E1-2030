package br.edu.infnet.app;

public class PedidoNaoProcessadoException extends Exception {

	private static final long serialVersionUID = 1L;
	
	public PedidoNaoProcessadoException(String mensagem) {
		super(mensagem);
	}
}