package Unidade4;

import java.util.Scanner;

public class Uni4Exe21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float altura, massa;
        double imc;
        String resultado = "";
        System.out.println("Digite a altura: ");
        altura = scanner.nextFloat();
        System.out.println("Digite a massa: ");
        massa = scanner.nextFloat();
        imc = massa / Math.pow(altura, 2);
        if (imc < 18.5) {
            resultado = "Magreza";
        } else if (imc >= 18.5 && imc <= 24.9) {
            resultado = "Saúdavel";
        } else if (imc >= 25.0 && imc <= 29.9) {
            resultado = "Sobrepeso";
        } else if (imc >= 30.0 && imc <= 34.9) {
            resultado = "Obesidade Gral I";
        } else if (imc >= 35.0 && imc <= 39.9) {
            resultado = "Obesidade Grau II (Severa)";
        } else {
            if (imc >= 40) {
                resultado = "Obesidade Grau III (Mórbida)";
            }
        }
        System.out.println(resultado);
        scanner.close();
    }
}
