package AtividadesDoWhile;

import java.util.Scanner;

public class CaixaEletrônicoVirtual {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int opcao;
		double saldo = 1000;
		double valor;

		do {

			System.out.println("\n=== CAIXA ELETRÔNICO ===");
			System.out.println("1 - Consultar saldo");
			System.out.println("2 - Depositar dinheiro");
			System.out.println("3 - Sacar dinheiro");
			System.out.println("4 - Encerrar sistema");

			System.out.print("Escolha uma opção: ");
			opcao = ler.nextInt();

			if (opcao == 1) {

				System.out.println("Saldo atual: R$ " + saldo);

			} else if (opcao == 2) {

				System.out.print("Digite o valor do depósito: ");
				valor = ler.nextDouble();

				saldo = saldo + valor;

				System.out.println("Depósito realizado!");
				System.out.println("Novo saldo: R$ " + saldo);

			} else if (opcao == 3) {

				System.out.print("Digite o valor do saque: ");
				valor = ler.nextDouble();

				if (valor <= saldo) {

					saldo = saldo - valor;

					System.out.println("Saque realizado!");
					System.out.println("Novo saldo: R$ " + saldo);

				} else {

					System.out.println("Saldo insuficiente");

				}

			} else if (opcao == 4) {

				System.out.println("Sistema encerrado.");

			} else {

				System.out.println("Opção inválida!");

			}

		} while (opcao != 4);

		ler.close();
	}
}
