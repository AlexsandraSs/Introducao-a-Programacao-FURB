package Unidade4;

import java.util.Scanner;

public class Uni4Exe15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int meses;
        System.out.println("Digite a quantidade de meses que o funcionário foi admitido: ");
        meses = scanner.nextInt();

        if (meses > 0 && meses < 13) {
            System.out.println("O funcionário irá receber 5% de reajuste");
        } else if (meses >= 13 && meses <= 48) {
            System.out.println("O funcionário irá receber 7% de reajuste");
        } else {
            System.out.println("Reajuste não informado");
        }
        scanner.close();
    }
}
