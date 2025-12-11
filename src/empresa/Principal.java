package empresa;

// Importação da biblioteca para receber Input do usuario.
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// Define novo Cofrinho
		Cofrinho seuCofrinho = new Cofrinho();

		// Define a input do usuario
		Scanner teclado = new Scanner(System.in);

		// Mensagem de apresentção.
		System.out.println("Bem vindo ao trabalho da disciplina de Programação Orientada a Objetos (POO)!\n"
				+ "Esse é o trabalho desenvolvido pelo aluno João Paulo Veres - RU: 5479260\n"
				+ "Atividade Prática - COFRINHO");

		// Menu Inicial com as opções.
		String menuInicial = ("\nMenu Inicial:\n"
				+ "1 - Adicionar uma moeda\n" 
				+ "2 - Remover uma moeda\n"
				+ "3 - Listar moedas do cofrinho\n" 
				+ "4 - Calcular total do cofrinho (R$)\n"
				+ "0 - Encerrar programa\n" 
				+ "Escolha uma das opções:");

		// Menu da opção de Adicionar as Moedas ao Cofrinho.
		String menu1 = ("\nMenu Adicionar Moedas:\n" 
				+ "Tipos Disponiveis:\n" 
				+ "1 - Real || 2 - Dólar || 3 - Euro\n"
				+ "0 - Voltar ao Menu Inicial\n" 
				+ "Escolha um dos tipos ou retorne ao Menu Inicial:");
		
		// Menu da opção de Remover as Moedas do Cofrinho.
		String menu2 = ("\nMenu Remover Moedas:\n"
				+ "Digite o codigo da moeda que deseja remover:\n"
				+ "Digite -1 para sair sem remover nada.");

		int opcaoUsuario = -1;

		// Loop para acesso as opções do Menu Inicial:
		while (opcaoUsuario != 0) {

			// Chama a função de ValidarInteiro e imprime o Menu Inicial e define o range da input.
			opcaoUsuario = Validacao.validarInteiro(teclado, menuInicial, 0, 4);
			// Opção de Adicionar Moedas ao Cofrinho:
			if (opcaoUsuario == 1) {
				int tipoMoeda = -1;

				// Loop oara opção da input do menu de Adicionar Moedas:
				while (tipoMoeda != 0) {
					// Valida a input e imprime o menu de Adciionar Moedas e define o range.
					tipoMoeda = Validacao.validarInteiro(teclado, menu1, 0, 3);

					// Adicionar Moedas tipo Real:
					if (tipoMoeda == 1) {
						double valorMoeda = Validacao.validarDouble(teclado, "Digite o Valor da Moeda R$:");
						seuCofrinho.Adicionar(new Real(valorMoeda));
						System.out.println("Moeda Adicionada com Sucesso!");
					// Adicionar Moedas tipo Dólar:
					} else if (tipoMoeda == 2) {
						double valorMoeda = Validacao.validarDouble(teclado, "Digite o Valor da Moeda $:");
						seuCofrinho.Adicionar(new Dolar(valorMoeda));
						System.out.println("Moeda Adicionada com Sucesso!");
					// Adicionar Moedas tipo Euro.
					} else if (tipoMoeda == 3) {
						double valorMoeda = Validacao.validarDouble(teclado, "Digite o Valor da Moeda €:");
						seuCofrinho.Adicionar(new Euro(valorMoeda));
						System.out.println("Moeda Adicionada com Sucesso!");
					// Opção de voltar ao Menu Inicial.
					} else if (tipoMoeda == 0) {
						System.out.println("Voltando ao Menu Inicial...");
						break;
					} else {
						System.out.println("Opcao Invalida!");
					}
				}
			}

			// Opção de Remover Moedas do Cofrinho:
			else if (opcaoUsuario == 2) {
				// Chama o metodo para listar as moedas
				seuCofrinho.listagemMoedas();
				
				// Valida se o cofrinho não esta vazio e volta ao Menu Inicial
				if (seuCofrinho.tamanho() == 0) {
					System.out.println("Voltando ao Menu Inicial...");
				}
				// Não estiver vazio, valida a input e imprime o Menu Remover Moedas e define o range com base na quantidade de moedas.
				else {
					int indice = Validacao.validarInteiro(teclado, menu2, -1, seuCofrinho.tamanho() -1);
						// Opção para caso o usuario desista de remover moedas.
						if (indice == -1) {
							System.out.println("Voltando ao Menu Inicial...");
					}
					// Opçào para remover a moeda com base no indice dela no Array.
					else {
						Moeda remover = seuCofrinho.getMoeda(indice);
						seuCofrinho.Remover(remover);
						System.out.println("Moeda removida com sucesso!");
					}
				}
			}
			
			// Opção de Lista Moedas do Cofrinho:
			else if (opcaoUsuario == 3) {
				// Chama o metodo para listar as moedas.
				seuCofrinho.listagemMoedas();
				System.out.println("Voltando ao Menu Inicial...");
			}
			
			// Opção de Valor Total do Cofrinho Convertido para Real:
			else if (opcaoUsuario == 4) {
				// Chama o metodo de converter total.
				seuCofrinho.totalConvertido();
			}
			// Opção para Encerrar o Programa:
			else {
				System.out.println("Encerrando o programa!\n"
						+ "Obrigado por participar!\n");
			}
		}

	}

}
