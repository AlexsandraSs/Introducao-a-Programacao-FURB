package Unidade5;

public class Uni5Exe02 {
	public static void main(String[] args) {
		int somaDosPares = 0, somaDosImpares = 0;

		for (int i = 1; i <= 100; i++) {
			if (i % 2 == 0) {
				somaDosPares += i;
			} else {
				somaDosImpares += i;
			}
		}
		System.out.println("Soma dos numeros pares: " + somaDosPares);
		System.out.println("Soma dos numeros Ímpares: " + somaDosImpares);
	}
}
