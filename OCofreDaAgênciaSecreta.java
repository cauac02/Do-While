package AtividadesDoWhile;

import java.util.Scanner;

public class OCofreDaAgênciaSecreta {
	public static void main(String[] args) {

//ENTRADA
		int senhaDigitada = 0, senhaCorreta = 1234;
		int tentativas = 0;
		Scanner ler = new Scanner(System.in);

//PROCESSAMENTO
		System.out.println("Cofre da Agência Secreta, Seja Bem Vindo");
		do {
			tentativas++;
			System.out.println("Digite sua senha, por favor ");
			senhaDigitada = ler.nextInt();

			if (senhaDigitada != senhaCorreta) {
				System.out.println(" Acesso Negadoo!!! ");
				senhaDigitada = ler.nextInt();
			}
		} while (senhaDigitada != senhaCorreta);

// SAÍDA
		System.out.println("Acesso Liberado");
		System.out.println("Tentativas: " + tentativas);

		ler.close();
	}
}