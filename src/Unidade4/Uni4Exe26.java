package Unidade4;

import java.util.Scanner;

public class Uni4Exe26 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		char opcao;
		System.out.printf("Escolha uma opção: %nT: calcula a área de um triângulo de base b e altura h "
				+ "%nQ: calcula a área de um quadrado de lado l "
				+ "%nR: calcula a área de um retângulo de base b e altura h "
				+ "%nC: calcula a área de um circulo de raio r %n");
		opcao = scanner.next().toUpperCase().charAt(0);
		switch (opcao) {
			case 'T':
				System.out.println("Digite a base e a altura do triangulo");
				float base = scanner.nextFloat();
				float altura = scanner.nextFloat();
				System.out.println("Àrea do triangulo = " + (base * altura) / 2);
				break;
			case 'Q':
				System.out.println("Digite o lado: ");
				float lado = scanner.nextFloat();
				System.out.println("Àrea do quadrado = " + lado * lado);
				break;
			case 'R':
				System.out.println("Digite a base e a altura do retangulo: ");
				float baseRetangulo = scanner.nextFloat();
				float alturaRetangulo = scanner.nextFloat();
				System.out.println("Àrea do retangulo = " + baseRetangulo * alturaRetangulo);
				break;
			case 'C':
				System.out.println("Digite o raio: ");
				float raio = scanner.nextFloat();
				System.out.printf("Àrea do circulo = %.2f", Math.PI * Math.pow(raio, 2));
				break;
			default:
				System.out.println("Opção invalida");
		}
		scanner.close();
	}
}
