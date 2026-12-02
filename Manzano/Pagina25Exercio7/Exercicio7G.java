package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7G {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite A: ");
        int a = entradadaDeDados.nextInt();
        System.out.print("Digite B: ");
        int b = entradadaDeDados.nextInt();
        System.out.print("Digite C: ");
        int c = entradadaDeDados.nextInt();
        System.out.print("Digite D: ");
        int d = entradadaDeDados.nextInt();

        System.out.println("--- SOMAS ---");
        System.out.println("A + B = " + (a + b));
        System.out.println("A + C = " + (a + c));
        System.out.println("A + D = " + (a + d));
        System.out.println("B + C = " + (b + c));
        System.out.println("B + D = " + (b + d));
        System.out.println("C + D = " + (c + d));

        System.out.println("--- MULTIPLICAÇÕES ---");
        System.out.println("A * B = " + (a * b));
        System.out.println("A * C = " + (a * c));
        System.out.println("A * D = " + (a * d));
        System.out.println("B * C = " + (b * c));
        System.out.println("B * D = " + (b * d));
        System.out.println("C * D = " + (c * d));

        entradadaDeDados.close();
    }
}