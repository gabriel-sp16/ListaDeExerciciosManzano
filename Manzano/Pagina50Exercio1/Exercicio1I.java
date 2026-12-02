package Manzano.Pagina50Exercio1;

import java.util.Scanner;

public class Exercicio1I {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int valor;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        boolean leuAlgumPositivo = false;

        do {
            System.out.print("Digite um valor inteiro positivo (ou negativo para encerrar): ");
            valor = entradaDeDados.nextInt();

            if (valor >= 0) {
                leuAlgumPositivo = true;
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }
            }
        } while (valor >= 0);

        if (leuAlgumPositivo) {
            System.out.println("Maior valor positivo informado: " + maior);
            System.out.println("Menor valor positivo informado: " + menor);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }

        entradaDeDados.close();
    }
}
