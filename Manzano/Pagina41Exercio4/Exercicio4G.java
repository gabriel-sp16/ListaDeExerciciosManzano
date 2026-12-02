package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4G {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        int[] numeros = new int[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            numeros[i] = entradaDeDados.nextInt();
        }

        System.out.println("Números divisíveis por 2 e 3 simultaneamente:");
        for (int n : numeros) {
            if (n % 2 == 0 && n % 3 == 0) {
                System.out.println(n);
            }
        }

        entradaDeDados.close();
    }
}
