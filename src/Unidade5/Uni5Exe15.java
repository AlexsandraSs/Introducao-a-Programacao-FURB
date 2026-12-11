package Unidade5;

import java.util.Scanner;

public class Uni5Exe15 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String nome = "";
		float p1, p2, media;

		while (!nome.equals("fim")) {
			System.out.println("Nome: ");
			nome = scanner.next();
			if (!nome.equals("fim")) {
				System.out.println("Digite a nota 1: ");
				p1 = scanner.nextFloat();
				System.out.println("Digite a nota 2: ");
				p2 = scanner.nextFloat();

				media = (p1 + p2) / 2;
				System.out.printf("A media do(a)  %s é %.2f %n", nome, media);
			}
		}

		scanner.close();
	}
}
