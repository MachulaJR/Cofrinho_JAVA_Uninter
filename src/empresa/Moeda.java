package empresa;

public abstract class Moeda {
	
	public double valor;
		
    /**
     * Construtor da classe Moeda.
     *
     * @param valor Valor da moeda.
     */
	public Moeda(double valor) {
		super();
		this.valor = valor;
	}

    /**
     * Exibe as informações da moeda.
     * Este método deve ser sobrescrito pelas subclasses.
     */
	public void info() {
	}
	
    /**
     * Converte o valor da moeda para reais.
     * Este método pode ser sobrescrito pelas subclasses com a lógica de conversão específica.
     *
     * @return Valor convertido em reais.
     */
	public double converter() {
		return valor;
	}


}
