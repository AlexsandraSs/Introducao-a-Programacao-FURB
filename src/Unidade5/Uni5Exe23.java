package Unidade5;

import java.util.Scanner;

public class Uni5Exe23 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String nome;
		int quantidadeProdutos, quantidadeVendida, contadorProdutos = 0;
		double totalVendas, comissao, salario, preco, valorProduto;
		char resposta = 'S';

		while (resposta == 'S') {
			System.out.println("Digite o nome do vendedor: ");
			nome = scanner.next();
			System.out.println("Digite a quantidade de produtos:");
			quantidadeProdutos = scanner.nextInt();

			totalVendas = 0;
			contadorProdutos = 0;

			while (contadorProdutos < quantidadeProdutos) {
				System.out.println("Digite o valor unitario: ");
				preco = scanner.nextDouble();
				System.out.println("Digite a quantidade vendida: ");
				quantidadeVendida = scanner.nextInt();

				valorProduto = quantidadeVendida * preco;

				totalVendas += valorProduto;

				contadorProdutos++;
			}

			comissao = totalVendas * 0.30;
			salario = comissao;
			System.out.println("Vendedor: " + nome);
			System.out.println("Total de venda em R$ " + totalVendas);
			System.out.println("Salario de R$ " + salario);

			System.out.println("Deseja cadastrar outro vendedor? (S/N)");
			resposta = scanner.next().toUpperCase().charAt(0);

		}

		scanner.close();
	}
}
