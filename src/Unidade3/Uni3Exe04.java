package Unidade3;

import java.util.Scanner;

public class Uni3Exe04 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a 1° nota do aluno: ");
		double nota1 = scanner.nextDouble();
		System.out.println("Digite a 2° nota do aluno: ");
		double nota2 = scanner.nextDouble();
		System.out.println("Digite a 3° nota do aluno: ");
		double nota3 = scanner.nextDouble();

		double media = ((nota1 * 5) + (nota2 * 3) + (nota3 * 2)) / 10;
		System.out.printf("%.2f", media);

		scanner.close();
	}
}
