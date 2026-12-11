package Unidade2;

import java.util.Scanner;

/*Analise: A descrição apresenta todos os elementos necessários para resolver o problema.
 *Entrada: valor do raio
 *Processo: areaDaCircunferencia = raio² * PI
 *Saida: areaDaCircunferencia */
public class Uni2Exe03 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o valor de raio:");
		double raio = scanner.nextDouble();

		double areaDaCircunferencia = Math.pow(raio, 2) * Math.PI;
		System.out.printf("A área da circunferência é: %.2f", areaDaCircunferencia);

		scanner.close();
	}
}
