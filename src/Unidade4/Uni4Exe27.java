package Unidade4;

import java.util.Scanner;

public class Uni4Exe27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int horaChegada, minutoChegada, horaSaida, minutoSaida,
                chegadaEmMinutos, saidaEmMinutos, tempoEmMinutos, horas,
                minutos, horasCobradas;

        float preco;

        System.out.println("Digite a hora e minuto de chegada: ");
        horaChegada = scanner.nextInt();
        minutoChegada = scanner.nextInt();
        System.out.println("Digite a hora e minuto de saída: ");
        horaSaida = scanner.nextInt();
        minutoSaida = scanner.nextInt();

        chegadaEmMinutos = (horaChegada * 60) + minutoChegada;
        saidaEmMinutos = (horaSaida * 60) + minutoSaida;
        tempoEmMinutos = saidaEmMinutos - chegadaEmMinutos;

        horas = tempoEmMinutos / 60;
        minutos = tempoEmMinutos % 60;

        if (minutos == 0) {
            horasCobradas = horas;
        } else if (minutos < 30) {
            horasCobradas = horas;
        } else {
            horasCobradas = horas + 1;
        }

        if (horasCobradas == 0) {
            horasCobradas = 1;
        }

        switch (horasCobradas) {

            case 1:
                preco = 5.0f;
                break;

            case 2:
                preco = 10.0f;
                break;

            case 3:
                preco = 17.50f;
                break;

            case 4:
                preco = 25.0f;
                break;

            default:
                preco = 25.0f + (horasCobradas - 4) * 10.0f;
                break;
        }
        System.out.printf("Tempo estacionado = %d hora(s) e %d minuto(s)%nPreço cobrado = R$%.2f%n", horas, minutos,
                preco);
        scanner.close();
    }
}
