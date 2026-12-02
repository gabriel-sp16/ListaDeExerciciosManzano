package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4A {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o primeiro valor inteiro: ");
        int a = entradadaDeDados.nextInt();

        System.out.print("Digite o segundo valor inteiro: ");
        int b = entradadaDeDados.nextInt();

        int diferenca;
        if (a > b) {
            diferenca = a - b;
        } else {
            diferenca = b - a;
        }

        System.out.println("A diferença do maior pelo menor é: " + diferenca);
        entradadaDeDados.close();
    }
}
