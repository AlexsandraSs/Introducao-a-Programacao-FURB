package Unidade5;

public class Uni5Exe21 {
	public static void main(String[] args) {
		double chico = 1.50 * 100, ze = 1.10 * 100;
		int qtdAno = 0;

		while (chico > ze) {
			chico += 2;
			ze += 3;
			qtdAno++;
		}
		System.out.println("Serão necessários: " + qtdAno + " anos");
	}

}
