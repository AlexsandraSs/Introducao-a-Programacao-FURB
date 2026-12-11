package Unidade5;

public class Uni5Exe11 {
	public static void main(String[] args) {
		int totalDeBiscoitos = 0, biscoitos = 1;

		for (int hora = 1; hora <= 16; hora++) {
			totalDeBiscoitos += biscoitos;
			biscoitos *= 3;
		}

		System.out.println(
				"A quantidade de biscoitos quebrados ao final de cada dia é de: " + totalDeBiscoitos + " biscoitos.");
	}
}
