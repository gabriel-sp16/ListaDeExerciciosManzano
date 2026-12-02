package Manzano.Pagina46Exercio1;

import java.util.Scanner;

public class Exercicio1L {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite um valor inteiro positivo (ou negativo para encerrar): ");
        int valor = entradaDeDados.nextInt();

        if (valor < 0) {
            System.out.println("Nenhum valor positivo foi informado.");
        } else {
            int maior = valor;
            int menor = valor;

            while (valor >= 0) {
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }

                System.out.print("Digite outro valor inteiro positivo (ou negativo para encerrar): ");
                valor = entradaDeDados.nextInt();
            }

            System.out.println("Maior valor positivo informado: " + maior);
            System.out.println("Menor valor positivo informado: " + menor);
        }

        entradaDeDados.close();
    }
}
