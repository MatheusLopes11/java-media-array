package main;

import java.util.Scanner;

public class Metodos {

    public static double[] solicitaNotas(Scanner entrada, int quantidade) {

        double[] notas = new double[quantidade];

        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Digite a %dª nota: ", i + 1);
            notas[i] = entrada.nextDouble();
        }

        return notas;
    }

    public static double calculaMedia(double[] notas) {

        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.length;
    }
}