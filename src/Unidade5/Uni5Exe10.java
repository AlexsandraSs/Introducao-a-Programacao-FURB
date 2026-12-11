package Unidade5;

public class Uni5Exe10 {
	public static void main(String[] args) {

		for (int num1 = 0; num1 <= 10000; num1++) {
			for (int num2 = 0; num2 <= 10000; num2++) {
				// System.out.println(num1 + "-" + num2);

				int soma = (num1 + num2);
				int total = soma * soma;
				String termo1 = num1 + "" + num2;
				String termo2 = "" + total;

				if (termo1.equals(termo2)) {
					System.out.println(num1 + " + " + num2 + " = " + soma + " -> " + soma + "²" + " = " + total);
				}
			}
		}
	}
}
