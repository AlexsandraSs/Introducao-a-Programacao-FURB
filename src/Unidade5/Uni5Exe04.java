package Unidade5;

public class Uni5Exe04 {
	public static void main(String[] args) {
		float valorDeS = 0;

		for (int i = 1; i <= 20; i++) {
			float numerador = 2 * i + 1;
			float denominador = i * (i + 1);

			valorDeS += numerador / denominador;
		}
		System.out.printf("O resultado da soma dos 20 termos é: %.4f%n", valorDeS);
	}
}
