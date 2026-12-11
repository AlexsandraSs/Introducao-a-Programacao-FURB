package Unidade4;

import java.util.Scanner;

public class Uni4Exe01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int horasTrabalhadasMes;
        float valorPorHora, horaExtra;
        System.out.println("Informe o numero de horas trabalhadas no mês: ");
        horasTrabalhadasMes = scanner.nextInt();
        System.out.println("Informe o valor por hora: ");
        valorPorHora = scanner.nextFloat();

        float salarioTotal = horasTrabalhadasMes * valorPorHora;

        if (horasTrabalhadasMes > 160) {
            horaExtra = (horasTrabalhadasMes - 160) * (valorPorHora / 2);
            salarioTotal += horaExtra;
        }

        System.out.println("O salário total é: " + salarioTotal);

        scanner.close();
    }
}
