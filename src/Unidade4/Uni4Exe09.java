package Unidade4;

import java.util.Scanner;

public class Uni4Exe09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero1, numero2;
        System.out.println("infome o primeiro valor: ");
        numero1 = scanner.nextInt();
        System.out.println("infome o segundo valor: ");
        numero2 = scanner.nextInt();

        if (numero1 % numero2 == 0 || numero2 % numero1 == 0) {
            System.out.println("Os valores são múltiplos.");
        } else {
            System.out.println("Os valores não são múltiplos.");
        }

        scanner.close();
    }
}
