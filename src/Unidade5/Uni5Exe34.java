package Unidade5;

import java.util.Scanner;

public class Uni5Exe34 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int opcao, diarias, contadorHospedes = 0;
		double total, taxa;
		String nome;

		do {
			System.out.println("1 - Encerrar a conta de um hóspede");
			System.out.println("2 - Verificar número de contas encerradas");
			System.out.println("3 - Sair");
			System.out.print("Escolha uma opção: ");

			opcao = scanner.nextInt();

			switch (opcao) {

			case 1:
				scanner.nextLine();

				System.out.print("Nome do hóspede: ");
				nome = scanner.nextLine();

				System.out.print("Número de diárias: ");
				diarias = scanner.nextInt();

				if (diarias < 15) {
					taxa = 7.50;
				} else if (diarias == 15) {
					taxa = 6.50;
				} else {
					taxa = 5.00;
				}

				total = (50 + taxa) * diarias;
				System.out.println("Hóspede: " + nome);
				System.out.println("Total a pagar: R$ " + total);
				contadorHospedes++;
				break;

			case 2:
				System.out.println("Contas encerradas: " + contadorHospedes);
				break;

			case 3:
				break;

			default:
				System.out.println("Opção incorreta");
				break;
			}

		} while (opcao != 3);

		scanner.close();
	}
}
