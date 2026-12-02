package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7I {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor inteiro de A: ");
        int a = entradadaDeDados.nextInt();

        System.out.print("Digite o valor inteiro de B: ");
        int b = entradadaDeDados.nextInt();

        int diferenca = a - b;
        int resultado = diferenca * diferenca;

        System.out.println("O quadrado da diferença (A - B)² é: " + resultado);

        entradadaDeDados.close();
    }
}
