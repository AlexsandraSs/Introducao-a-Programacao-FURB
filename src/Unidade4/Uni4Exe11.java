package Unidade4;

import java.util.Scanner;

public class Uni4Exe11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade1, idade2, idade3;
        System.out.println("informe a primeira idade: ");
        idade1 = scanner.nextInt();
        System.out.println("informe a segunda idade: ");
        idade2 = scanner.nextInt();
        System.out.println("informe a terceira idade: ");
        idade3 = scanner.nextInt();

        if (idade1 == idade2 && idade2 == idade3) {
            System.out.println("TRIGÊMEOS");
        } else if (idade1 == idade2 || idade1 == idade3) {
            System.out.println("GÊMEOS");
        } else {
            System.out.println("APENAS IRMÃOS");
        }
        scanner.close();
    }
}
