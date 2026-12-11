package Unidade5;

import java.util.Scanner;

public class Uni5Exe24 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double limiteKg, limiteGramas, pesoPeixe, total = 0;
		char resposta = 'S';

		System.out.println("Digite o limite diario em kg: ");
		limiteKg = scanner.nextDouble();

		limiteGramas = limiteKg * 1000;

		while (resposta == 'S') {
			System.out.println("Digite o peso do peixe em gramas: ");
			pesoPeixe = scanner.nextDouble();

			total += pesoPeixe;
			System.out.println("Peso total da pesca: " + total + " gramas");

			if (total > limiteGramas) {
				System.out.println("Limite diário foi excedido.");
				break;
			}
			System.out.println("Deseja informar o peso de mais um peixe: S (SIM) / N (NAO)?");
			resposta = scanner.next().toUpperCase().charAt(0);
		}
		scanner.close();
	}
}
