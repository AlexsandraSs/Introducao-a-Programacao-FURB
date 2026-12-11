package Unidade5;

import java.util.Scanner;

public class Uni5Exe30 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// obs: como o enunciado informa que o usuario informara o valor de N e K,
		// mas não diz que o usuario tbm vai informar o valor de M.
		// O valor foi definido no programa como um valor fixo,
		// podendo ser alterado para futuros testes.
		int N, K, M = 30, somaDentro = 0, somaFora = 0;
		String elementos = "", elementosDentro = "", elementosFora = "";

		System.out.print("Informe o valor inicial N: ");
		N = scanner.nextInt();

		System.out.print("Informe o decremento K: ");
		K = scanner.nextInt();

		while (N > 0) {
			elementos = elementos + N + " ";

			if (M >= N) {
				M = M - N;
				somaDentro = somaDentro + N;
				elementosDentro = elementosDentro + N + " ";
			} else {
				somaFora = somaFora + N;
				elementosFora = elementosFora + N + " ";
			}

			N = N - K;
		}
		System.out.println("Elementos disponíveis: " + elementos);
		System.out.println("Elementos que entraram: " + elementosDentro);
		System.out.println("Elementos que ficaram fora: " + elementosFora);
		System.out.println("Soma dos elementos que entraram: " + somaDentro);
		System.out.println("Soma dos elementos que ficaram fora: " + somaFora);

		scanner.close();
	}
}
