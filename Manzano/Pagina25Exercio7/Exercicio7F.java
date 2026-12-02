package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7F {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        String a = entradaDeDados.nextLine();

        System.out.print("Digite o valor de B: ");
        String b = entradaDeDados.nextLine();

        String aux = a;
        a = b;
        b = aux;

        System.out.println("Novo valor de A: " + a);
        System.out.println("Novo valor de B: " + b);

        entradaDeDados.close();
    }
}
