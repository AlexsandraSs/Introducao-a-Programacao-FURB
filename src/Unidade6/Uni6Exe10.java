package Unidade6;

import java.util.Scanner;

public class Uni6Exe10 {

	public Uni6Exe10() {
		int tamanho = 50;
		int[] vetor = new int[tamanho];
		int posicaoFim = 0;
		Scanner scanner = new Scanner(System.in);

		int opcao = 0;

		do {
			System.out.println("____________ Menu ____________");
			System.out.println("1 - Incluir valor");
			System.out.println("2 - Pesquisar valo");
			System.out.println("3 - Alterar valor");
			System.out.println("4 - Excluir valor");
			System.out.println("5 - Mostrar valores");
			System.out.println("6 - Ordenar valores");
			System.out.println("7 - Inverter valores");
			System.out.println("8 - Sair do sistema");
			System.out.println("Opção: ");

			opcao = scanner.nextInt();

			switch (opcao) {

			case 1:
				posicaoFim = incluiValor(scanner, vetor, posicaoFim);
				break;

			case 2:

				pesquisarValor(scanner, vetor, posicaoFim);

				break;

			case 3:

				alterarValor(scanner, vetor, posicaoFim);

				break;

			case 4:

				posicaoFim = excluirValor(scanner, vetor, posicaoFim);

				break;

			case 5:

				mostrarValores(vetor, posicaoFim);

				break;

			case 6:

				ordenarValores(vetor, posicaoFim);

				break;

			case 7:

				inverterValores(vetor, posicaoFim);

				break;

			case 8:

				System.out.println("Até a proxima!");

				break;

			default:

				System.out.println("Opção invalida, por favor digite a opção novamente.");

				break;

			}

		} while (opcao != 8);

	}

	private int incluiValor(Scanner scanner, int[] vetor, int posicaoFim) {

		if (posicaoFim >= vetor.length) {

			System.out.println("O vetor está cheio");

		} else {

			System.out.println("Digite um número");

			System.out.println("Número:");

			int numero = scanner.nextInt();

			vetor[posicaoFim] = numero;

			posicaoFim++;

		}

		return posicaoFim;

	}

	private int pesquisarValor(Scanner scanner, int[] vetor, int posicaoFim) {

		System.out.println("Digite um número para pesquisar");

		System.out.println("Número: ");

		int numero = scanner.nextInt();

		int indiceNumeroPesquisado = -1;

		boolean encontrado = false;

		for (int i = 0; i < posicaoFim; i++) {

			if (vetor[i] == numero) {

				indiceNumeroPesquisado = i;

				encontrado = true;

				break;

			}

		}

		if (encontrado) {

			System.out.println("Valor encontrado na posição " + indiceNumeroPesquisado);

		} else {

			System.out.println("O número não foi encontrado");

		}

		return indiceNumeroPesquisado;

	}

	private void alterarValor(Scanner scanner, int[] vetor, int posicaoFim) {

		int indice = pesquisarValor(scanner, vetor, posicaoFim);

		if (indice >= 0) {

			System.out.println("Digite o novo valor para substituir");

			System.out.println("Novo numero");

			int numero = scanner.nextInt();

			vetor[indice] = numero;

		}

	}

	private int excluirValor(Scanner scanner, int[] vetor, int posicaoFim) {

		int indice = pesquisarValor(scanner, vetor, posicaoFim);

		if (indice >= 0) {

			for (int i = indice; i < posicaoFim - 1; i++) {

				if (i + 1 < posicaoFim) {

					vetor[i] = vetor[i + 1];

				}

			}

			posicaoFim--;

			vetor[posicaoFim] = 0;

			System.out.println("O número foi excluido");

		} else {

			System.out.println("Número não foi excluido");

		}

		return posicaoFim;

	}

	private void mostrarValores(int[] vetor, int posicaoFim) {

		for (int i = 0; i < posicaoFim; i++) {

			System.out.println("vet[" + i + "] = " + vetor[i]);

		}

	}

	private void ordenarValores(int[] vetor, int posicaoFim) {

		for (int i = 0; i < posicaoFim - 1; i++) {

			for (int j = 0; j < posicaoFim - 1 - i; j++) {

				if (vetor[j] > vetor[j + 1]) {

					int auxiliar = vetor[j];

					vetor[j] = vetor[j + 1];

					vetor[j + 1] = auxiliar;

				}

			}

		}

	}

	private void inverterValores(int[] vetor, int posicaoFim) {

		for (int i = 0; i < posicaoFim / 2; i++) {

			int temp = vetor[i];

			vetor[i] = vetor[posicaoFim - 1 - i];

			vetor[posicaoFim - 1 - i] = temp;

		}

	}

	public static void main(String[] args) {

		new Uni6Exe10();

	}

}
