package Manzano.Pagina66Exercio1;

import java.util.Scanner;

public class Exercicio1H {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor da base (inteiro): ");
        int base = entradaDeDados.nextInt();

        System.out.print("Digite o valor do expoente (inteiro >= 0): ");
        int expoente = entradaDeDados.nextInt();

        long resultado = 1;
        for (int i = 1; i <= expoente; i++) {
            resultado *= base;
        }

        System.out.println(base + " elevado a " + expoente + " = " + resultado);
        entradaDeDados.close();
    }
}
