package empresa;

public class Euro extends Moeda{
	
    /**
     * Construtor da classe Euro.
     *
     * @param valor Valor da moeda em euros.
     */
	public Euro(double valor) {
		super(valor);		
	}

    /**
     * Exibe as informações da moeda Euro formatadas.
     */
	@Override
	public void info() {
	    System.out.printf("Moeda: Euro - Valor: € %.2f\n", valor);
	}

    /**
     * Converte o valor da moeda para reais.
     *
     * @return Valor convertido em reais com base na cotação do euro.
     */
	@Override
	public double converter() {
		double cotacaoEuro = 6.22;
		return valor * cotacaoEuro;
	}

}
