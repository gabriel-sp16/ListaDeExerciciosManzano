package Manzano.Pagina66Exercio1;

import java.util.Scanner;

public class Exercicio1B {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o número para ver a tabuada: ");
        int num = entradaDeDados.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        entradaDeDados.close();
    }
}
