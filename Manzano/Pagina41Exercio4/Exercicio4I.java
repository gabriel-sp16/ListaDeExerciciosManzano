package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4I {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int n = entradaDeDados.nextInt();

        if (n % 2 == 0) {
            System.out.println("O número " + n + " é PAR.");
        } else {
            System.out.println("O número " + n + " é ÍMPAR.");
        }

        entradaDeDados.close();
    }
}
