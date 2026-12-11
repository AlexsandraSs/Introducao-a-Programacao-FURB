package Unidade4;

import java.util.Scanner;

public class Uni4Exe03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero1, numero2;
        numero1 = scanner.nextInt();
        numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.printf("O valor %d é maior do que o valor %d", numero1, numero2);
        } else {
            System.out.printf("O valor %d é maior do que o valor %d", numero2, numero1);
        }
        scanner.close();
    }
}
