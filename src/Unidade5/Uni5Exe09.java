package Unidade5;

import java.util.Scanner;

public class Uni5Exe09 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String nome, alunos = "";
		int n, idade, quantidade = 0;
		System.out.println("Informe a quantidade de alunos - n = ");
		n = scanner.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.println("Digite o nome do aluno:");
			nome = scanner.next();
			System.out.println("Digite a idade do aluno: ");
			idade = scanner.nextInt();

			if (idade == 18) {
				if (alunos.equals("")) {
					alunos = nome;
				} else {
					alunos += " e " + nome;
				}
			}

			if (idade > 20) {
				quantidade++;
			}
		}

		System.out.println("Nomes dos alunos que tem 18 anos: " + alunos);
		System.out.println("Quantidade de alunos que tem idade acima de 20 anos: " + quantidade);
		scanner.close();
	}
}
