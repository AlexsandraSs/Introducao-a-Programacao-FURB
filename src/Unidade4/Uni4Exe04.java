package Unidade4;

import java.util.Scanner;

public class Uni4Exe04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float numero;
        numero = scanner.nextFloat();

        if (numero % 1 != 0) {
            System.out.println("Casas decimais foram digitadas.");
        } else {
            System.out.println("Casas decimais não foram digitadas.");
        }
        scanner.close();
    }
}
