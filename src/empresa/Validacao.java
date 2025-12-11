package empresa;

// Importação de bibliotecas:
import java.util.InputMismatchException;
import java.util.Scanner;

public class Validacao {

	/**
	 * Valida a entrada do usuário para garantir que seja um número inteiro dentro de um intervalo.
	 *
	 * @param teclado Scanner usado para capturar a entrada do usuário
	 * @param mensagem Mensagem para exibir o menu da opção escolhida
	 * @param min Valor mínimo permitido
	 * @param max Valor máximo permitido
	 * @return Um número inteiro válido dentro do intervalo especificado
	 */
    public static int validarInteiro(Scanner teclado, String mensagem, int min, int max) {
        int valor = -1;
        boolean valido = false;
        
        while (!valido) {
            System.out.println(mensagem);
            try {
                valor = teclado.nextInt();
                if (valor < min || valor > max) {
                    System.out.println("Opção fora do intervalo permitido (" + min + " a " + max + ").");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número inteiro.");
                teclado.next();
            }
        }
        return valor;
    }

    /** 
     * Valida a entrada do usuario para garantir que seja um número decimal positivo.
     * 
     * @param teclado Scanner usado para capturar a entrada do usuario.
     * @param mensagem Mensagem exibida ao usuário solicitando o valor decimal.
 	 * @return Um número decimal positivo fornecido pelo usuário.
     */
    public static double validarDouble(Scanner teclado, String mensagem) {
        double valor = 0;
        boolean valido = false;

        while (!valido) {
            System.out.println(mensagem);
            try {
                valor = teclado.nextDouble();
                if (valor <= 0) {
                    System.out.println("Valor fora do intervalo permitido");
                } else {
                    valido = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite um número decimal.");
                teclado.next();
            }
        }

        return valor;
    }
}
