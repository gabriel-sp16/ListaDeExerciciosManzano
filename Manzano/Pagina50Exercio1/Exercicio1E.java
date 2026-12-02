package Manzano.Pagina50Exercio1;

import java.util.Scanner;

public class Exercicio1E {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int contador = 1;
        long somatorioFatoriais = 0;

        do {
            System.out.print("Digite o " + contador + "º valor inteiro (>= 0): ");
            int valor = entradaDeDados.nextInt();

            long fatorial = 1;
            int j = 1;
            if (valor > 0) {
                do {
                    fatorial *= j;
                    j++;
                } while (j <= valor);
            }

            somatorioFatoriais += fatorial;
            contador++;
        } while (contador <= 15);

        System.out.println("Somatório das fatoriais dos 15 valores: " + somatorioFatoriais);
        entradaDeDados.close();
    }
}
