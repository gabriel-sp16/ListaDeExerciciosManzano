package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4B {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite um valor inteiro (positivo ou negativo): ");
        int n = entradaDeDados.nextInt();

        if (n < 0) {
            n = n * -1;
        }

        System.out.println("O valor positivo apresentado é: " + n);
        entradaDeDados.close();
    }
}