package Manzano.Pagina46Exercio1;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio1I {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        int contador = 1;
        double somatorio = 0.0;

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º valor: ");
            double valor = entradaDeDados.nextDouble();
            somatorio += valor;
            contador++;
        }

        double media = somatorio / 10.0;

        System.out.printf("Somatório total: %.2f%n", somatorio);
        System.out.printf("Média aritmética: %.2f%n", media);
        entradaDeDados.close();
    }
}