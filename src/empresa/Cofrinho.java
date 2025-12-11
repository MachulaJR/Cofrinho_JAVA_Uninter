package empresa;

// Importação da biblioteca para Array.
import java.util.ArrayList;

/**
 * Classe responsável por gerenciar uma coleção de moedas.
 * Permite adicionar, remover, listar e converter moedas armazenadas.
 */
public class Cofrinho {
	
	// Array oara armazenar as moedas.
	private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    /**
     * Adiciona uma moeda ao cofrinho.
     *
     * @param m Moeda a ser adicionada.
     */
	public void Adicionar(Moeda m) {
		listaMoedas.add(m);
	}
	
    /**
     * Remove uma moeda do cofrinho.
     *
     * @param m Moeda a ser removida.
     */
	public void Remover(Moeda m) {
		listaMoedas.remove(m);
	}
	
    /**
     * Lista todas as moedas presentes no cofrinho.
     * Exibe o índice e as informações de cada moeda.
     * Caso o cofrinho esteja vazio, exibe uma mensagem informativa.
     */
	public void listagemMoedas() {
	    if (listaMoedas.isEmpty()) {
	        System.out.println("O cofrinho está vazio.");
	        return;
	    }

	    System.out.println("Moedas no cofrinho:");
	    for (int i = 0; i < listaMoedas.size(); i++) {
	        System.out.print(i + " - ");
	        listaMoedas.get(i).info();
	    }
	}

    /**
     * Calcula e exibe o valor total das moedas convertidas para reais.
     * Caso o cofrinho esteja vazio, exibe uma mensagem informativa.
     */
	public void totalConvertido() {
	    if (listaMoedas.isEmpty()) {
	        System.out.println("O cofrinho está vazio.");
	        return;
	    }
	    
	    double total = 0;
	    for (Moeda m : listaMoedas) {
	    	total += m.converter();
	    }
	    
	    System.out.printf("Valor Total do Cofrinho convertido em Reais: R$ %.2f\n", total);
	}
	
    /**
     * Retorna a quantidade de moedas armazenadas no cofrinho.
     *
     * @return Número de moedas na lista.
     */
	public int tamanho() {
	    return listaMoedas.size();
	}

    /**
     * Retorna a moeda localizada em um índice específico da lista.
     *
     * @param indice Índice da moeda desejada.
     * @return Moeda correspondente ao índice informado.
     */
	public Moeda getMoeda(int indice) {
	    return listaMoedas.get(indice);
	}

}
