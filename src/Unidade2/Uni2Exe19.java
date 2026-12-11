package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado aprensenta todos os elementos necessários para resolver o problema (obs: C e D são entradas necessárias porque o enunciado solicita que sejam lidas, porém não participam do cálculo de A nem da saída.).
 * Entrada: b, c, d
 * Processo: a = b
 * Saida: a */
public class Uni2Exe19 {
	//Análise: considerando que o problema pede um valor, mas não um valor de tipo expecifico. Foi utilizado o tipo inteiro!
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Informe o valor de B: ");
		int b = scanner.nextInt();
		System.out.println("Informe o valor de C: ");
		int c = scanner.nextInt();
		System.out.println("Informe o valor de D: ");
		int d = scanner.nextInt();
		
		int a = b;
		
		System.out.println("O valor de A é: "+ a);
		
		scanner.close();
	}
}
