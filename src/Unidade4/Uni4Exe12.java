package Unidade4;

import java.util.Scanner;

public class Uni4Exe12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float lado1, lado2, lado3;
        System.out.println("Informe o comprimento do lado 1: ");
        lado1 = scanner.nextFloat();
        System.out.println("Informe o comprimento do lado2: ");
        lado2 = scanner.nextFloat();
        System.out.println("Informe o comprimento do lado3: ");
        lado3 = scanner.nextFloat();

        if (lado1 < (lado2 + lado3) && lado2 < (lado1 + lado3) && lado3 < (lado1 + lado2)) {
            if (lado1 == lado2 && lado1 == lado3) {
                System.out.println("é equilátero");
            } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
                System.out.println("é isósceles");
            } else {
                System.out.println("é escaleno");
            }
        } else {
            System.out.println("não forma um triângulo");
        }
        scanner.close();
    }
}
