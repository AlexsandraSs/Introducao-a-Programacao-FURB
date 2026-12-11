package Unidade3;

import java.util.Scanner;

public class Uni3Exe06 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o peso do prato montado pelo cliente: ");
		double pesoDoPrato = scanner.nextDouble();
		
		double valorAPagar = (pesoDoPrato - 0.75) * 25;
		System.out.printf("O valor do prato do cliente é R$%.2f", valorAPagar);
		
		scanner.close();
	}
}
