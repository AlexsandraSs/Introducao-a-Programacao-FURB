package Unidade4;

import java.util.Scanner;

public class Uni4Exe06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char letra;
        System.out.println("Informe um caracter: ");
        letra = scanner.next().toUpperCase().charAt(0);

        if (letra == 'M') {
            System.out.println("Masculino");
        } else if (letra == 'F') {
            System.out.println("Feminino");
        } else if (letra == 'I') {
            System.out.println("Não informado");
        } else {
            System.out.println("Entrada Incorreta");
        }
        scanner.close();
    }
}
