package AtividadesDoWhile;

import java.util.Scanner;

public class CORRIDAmaluca {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int carroA = 0;
		int carroB = 0;
		int metrosA, metrosB;

		do {

			System.out.print("Quantos metros o Carro A percorreu? ");
			metrosA = ler.nextInt();

			System.out.print("Quantos metros o Carro B percorreu? ");
			metrosB = ler.nextInt();

			carroA += metrosA;
			carroB += metrosB;

			// LIDERANÇAAA
			if (carroA > carroB) {
				System.out.println("Carro A está liderando!");
			} else if (carroB > carroA) {
				System.out.println("Carro B está liderando!");
			} else {
				System.out.println("Os carros estão empatados!");
			}

			System.out.println();

		} while (carroA < 100 && carroB < 100);

		// RESULTADO FINALLL
		if (carroA >= 100 && carroB >= 100) {
			System.out.println("EMPATE!");
		} else if (carroA >= 100) {
			System.out.println("Carro A venceu!");
		} else {
			System.out.println("Carro B venceu!");
		}

		System.out.println("Distância final Carro A: " + carroA + " metros");
		System.out.println("Distância final Carro B: " + carroB + " metros");

		ler.close();
	}
}
