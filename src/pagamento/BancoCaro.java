package pagamento;

import contratos.PagamentoOnline;

public class BancoCaro implements PagamentoOnline {
	private static final Double taxaServico = 0.5;
	
	
	@Override
	public boolean pagar(Double valor) {
        double total = valor + (valor * taxaServico);
        System.out.println("Total: " + String.format("%.2f", total));
		return true;
	}

}
