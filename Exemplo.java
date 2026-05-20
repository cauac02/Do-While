package AtividadesDoWhile;

import java.util.Scanner;

public class Exemplo {
	public static void main(String[] args) {

		int escolha;
		Scanner ler = new Scanner(System.in);

		do {
			System.out.println("---ESCOLHA SEU POKEMOM---");
			System.out.println("1 para Chamander");
			System.out.println("2 para Bulbassauro");
			System.out.println("3 para Squirtle");
			System.out.println("Digite sua escolha, por favor");
			escolha = ler.nextInt();

			switch (escolha) {
			case 1:
				System.out.println("UM POKEMOM DE FOGO! BOA ESCOLHA");
				break;
			case 2:

				System.out.println("UM TIPO DE PLANTA, ESSE POKEMOM É FORTE EM !!!");
				break;
			case 3:

				System.out.println("Um POKEMOM DE ÁGUA !!! OTIMO PARA QUEM É QUENTE!!!! ");
				break;
			default:
				System.out.println("ESCOLHA INVALIDAAA");
			}
		} while (escolha < 1 || escolha > 3);
		System.out.println("Saindo do labotarorio com seu novo pokemom ");
	}
}
