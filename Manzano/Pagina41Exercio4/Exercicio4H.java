package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4H {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o 1º número inteiro: ");
        int num = entradaDeDados.nextInt();
        int maior = num;
        int menor = num;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número inteiro: ");
            num = entradaDeDados.nextInt();

            if (num > maior) {
                maior = num;
            }
            if (num < menor) {
                menor = num;
            }
        }

        System.out.println("Maior valor informado: " + maior);
        System.out.println("Menor valor informado: " + menor);
        entradaDeDados.close();
    }
}
