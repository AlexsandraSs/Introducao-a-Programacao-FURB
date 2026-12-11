package Unidade4;

import java.util.Scanner;

public class Uni4Exe02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int valor;
        System.out.println("Informe um valor inteiro maior que 0: ");
        valor = scanner.nextInt();

        if (valor % 2 == 0) {
            System.out.println("Número é par");
        } else {
            System.out.println("Número é impar");
        }
        scanner.close();
    }
}
