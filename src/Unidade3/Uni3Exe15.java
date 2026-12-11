package Unidade3;

import java.util.Scanner;

public class Uni3Exe15 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numero = scanner.nextInt();
		int resto;
		
		int centena = numero / 100;
		resto = numero % 100;
		int dezena = resto / 10;
		resto = resto % 10;
		int unidade = resto / 1;
		
		System.out.printf("O numero informado foi %d%n%d centena(s) %d dezena(s) %d unidade(s)", numero, centena, dezena, unidade);

		scanner.close();
	}
}
