package Unidade5;

import java.util.Scanner;

public class Uni5Exe14 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String nome;
		float pC, pV, percentual, totalDeCompra = 0, totalDeVenda = 0, lucroTotal = 0;
		int menorQue10 = 0, entre10e20 = 0, maiorQue20 = 0;

		for (int i = 0; i < 20; i++) {
			System.out.println("Digite o nome da mercadoria: ");
			nome = scanner.next();
			System.out.println("Digite o preço de compra - PC: ");
			pC = scanner.nextFloat();
			System.out.println("Digite o preço de venda - PV: ");
			pV = scanner.nextFloat();

			percentual = ((pV - pC) / pC) * 100;

			if (percentual < 10) {
				menorQue10 += 1;
			} else if (percentual >= 10 && percentual <= 20) {
				entre10e20 += 1;
			} else {
				maiorQue20 += 1;
			}

			totalDeCompra += pC;
			totalDeVenda += pV;

		}

		lucroTotal = totalDeVenda - totalDeCompra;

		System.out.println("A quantidade de mercadorias que tiveram lucro menor que 10% foi de: " + menorQue10);
		System.out.println("A quantidade de mercadorias que tiveram lucro entre 10% e 20% foi de: " + entre10e20);
		System.out.println("A quantidade de mercadorias que tiveram lucro maior que 20% foi de: " + maiorQue20);
		System.out.println("O valor total de compra foi de: " + totalDeCompra);
		System.out.println("O valor total de venda foi de: " + totalDeVenda);
		System.out.println("O lucro total foi de: " + lucroTotal);
		scanner.close();
	}
}
