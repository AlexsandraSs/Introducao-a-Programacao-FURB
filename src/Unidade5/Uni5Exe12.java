package Unidade5;

import java.util.Scanner;

public class Uni5Exe12 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n, num = 1;
		System.out.println("Digite quantas linhas o triangulo terá - n = ");
		n = scanner.nextInt();

		for (int linha = 1; linha <= n; linha++) {
			for (int coluna = 1; coluna <= linha; coluna++) {
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}
		scanner.close();
	}
}
