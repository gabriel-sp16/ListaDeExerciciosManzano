package Manzano.Pagina46Exercio1;

import java.util.Scanner;

import java.util.Scanner;

public class Exercicio1A {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o número para ver a tabuada: ");
        int numero = entradaDeDados.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        entradaDeDados.close();
    }
}
