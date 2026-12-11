package Unidade2;

import java.util.Scanner;

/*Análise: O enunciado apresenta todos os elementos necessários para resolver o problema.
 *Entradas: num1, num2.
 *Processo: multiplicacao = num1 * num2.
 *Saída: multiplicacao. */
public class Uni2Exe02 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o primeiro número:");
		int num1 = scanner.nextInt();
		System.out.println("Digite o segundo número:");
		int num2 = scanner.nextInt();
		
		int multiplicacao = num1 * num2;
		System.out.println("A multiplicação dos números é:"+ multiplicacao);
		
		
		scanner.close();
	}
}
