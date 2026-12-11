package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessário para resolver o problema.
 *Entrada: valor
 *Processo: resto = valor, notas100 = resto / 100, resto = resto % 100, notas50 = resto / 50, resto = resto % 50,
 *notas20 = resto / 20, resto = resto % 20, notas10 = resto / 10, resto = resto % 10, notas5 = resto / 5;
 * resto = resto % 5, notas2 = resto / 2, resto = resto % 2, notas1 = resto / 1.
 *Saída: valor, notas100, notas50, notas20, notas10, notas5, notas2, notas1*/
public class Uni2Exe14 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		int valor = scanner.nextInt();
		int resto = valor;
		int notas100 = resto / 100;
		resto = resto % 100;
		int notas50 = resto / 50;
		resto = resto % 50;
		int notas20 = resto / 20;
		resto = resto % 20;
		int notas10 = resto / 10;
		resto = resto % 10;
		int notas5 = resto / 5;
		resto = resto % 5;
		int notas2 = resto / 2;
		resto = resto % 2;
		int notas1 = resto / 1;
		
		System.out.println(valor);
		System.out.printf("%d nota(s) de R$ 100,00%n", notas100);
        System.out.printf("%d nota(s) de R$ 50,00%n", notas50);
        System.out.printf("%d nota(s) de R$ 20,00%n", notas20);
        System.out.printf("%d nota(s) de R$ 10,00%n", notas10);
        System.out.printf("%d nota(s) de R$ 5,00%n", notas5);
        System.out.printf("%d nota(s) de R$ 2,00%n", notas2);
        System.out.printf("%d nota(s) de R$ 1,00%n", notas1);
        
		scanner.close();
	}
}
