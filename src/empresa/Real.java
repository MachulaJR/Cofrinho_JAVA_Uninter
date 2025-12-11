package empresa;

public class Real extends Moeda{
	 
    /**
     * Construtor da classe Real.
     *
     * @param valor Valor da moeda em reais.
     */
	public Real(double valor) {
		super(valor);
	}
	
    /**
     * Exibe as informações da moeda Real formatadas.
     */
	@Override
	public void info() {
	    System.out.printf("Moeda: Real - Valor: R$ %.2f\n", valor);
	}

    /**
     * Converte o valor da moeda para reais.
     *
     * @return Valor convertido em reais.
     */
	@Override
	public double converter() {
		double cotacaoReal = 1;
		return valor * cotacaoReal;
	}

}
