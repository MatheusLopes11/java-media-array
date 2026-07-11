package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("====================");
        System.out.println("CALCULADORA DE MÉDIA");
        System.out.println("====================\n");

        System.out.print("Quantas notas serão inseridas? ");
        int qtdEntradas = entrada.nextInt();

        System.out.println();

        double[] notas = Metodos.solicitaNotas(entrada, qtdEntradas);

        System.out.println();

        double media = Metodos.calculaMedia(notas);

        System.out.printf("Média: %.2f%n", media);

        entrada.close();
    }
}