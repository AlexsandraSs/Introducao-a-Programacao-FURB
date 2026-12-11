package Unidade5;

public class Uni5Exe03 {
	public static void main(String[] args) {

		float soma = 0;

		for (int i = 1; i <= 100; i++) {
			soma += 1.0 / i;
		}
		System.out.printf("%.2f", soma);
	}
}
