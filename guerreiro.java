package AtividadesDoWhile;

import java.util.Scanner;

public class guerreiro {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int vida = 100;
		int dano;

		do {

			System.out.println("Vida atual do guerreiro: " + vida);
			System.out.print("Digite o dano recebido: ");
			dano = ler.nextInt();
			vida = vida - dano;

			if (vida < 0) {
				vida = 0;
			}

			System.out.println("Vida restante: " + vida);
			System.out.println();

		} while (vida > 0);

		System.out.println("GAME OVER");
		ler.close();
	}

}
