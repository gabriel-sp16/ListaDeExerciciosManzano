package Manzano.Pagina50Exercio1;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio1F {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        double somatorio = 0.0;
        int totalLidos = 0;
        double valor;

        do {
            System.out.print("Digite um valor numérico positivo (ou negativo para encerrar): ");
            valor = entradaDeDados.nextDouble();

            if (valor >= 0) {
                somatorio += valor;
                totalLidos++;
            }
        } while (valor >= 0);

        if (totalLidos > 0) {
            double media = somatorio / totalLidos;
            System.out.printf("Total de valores lidos: %d%n", totalLidos);
            System.out.printf("Somatório total: %.2f%n", somatorio);
            System.out.printf("Média aritmética: %.2f%n", media);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }

        entradaDeDados.close();
    }
}
