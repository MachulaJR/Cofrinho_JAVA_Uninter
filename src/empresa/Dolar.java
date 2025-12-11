package empresa;

public class Dolar extends Moeda{

    /**
     * Construtor da classe Dolar.
     *
     * @param valor Valor da moeda em dólares.
     */
	public Dolar(double valor) {
		super(valor);
	}

    /**
     * Exibe as informações da moeda Dólar formatadas.
     */
	@Override
	public void info() {
	    System.out.printf("Moeda: Dólar - Valor: $ %.2f\n", valor);
	}

    /**
     * Converte o valor da moeda para reais.
     *
     * @return Valor convertido em reais com base na cotação do dólar.
     */
	@Override
	public double converter() {
		double cotacaoDolar = 5.40;
		return valor * cotacaoDolar;
	}
	
}
