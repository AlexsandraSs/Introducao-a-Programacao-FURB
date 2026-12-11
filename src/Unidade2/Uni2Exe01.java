package Unidade2;

import java.util.Scanner;

/*Análise: A descrição apresenta todos os elementos necessários para resolver o problema.
 * Entrada: num1, num2.
 * Processo: soma = num1 + num2 .
 * Saída: soma*/
public class Uni2Exe01 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o primeiro número:");
		int num1 = scanner.nextInt();
		System.out.println("Digite o segundo número:");
		int num2 = scanner.nextInt();
		
		int soma = num1 + num2;
		System.out.println("A soma dos números é: "+ soma);
		
		
		scanner.close();
	}
}
