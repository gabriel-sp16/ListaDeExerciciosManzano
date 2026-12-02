package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4K {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite um valor inteiro: ");
        int valor = entradaDeDados.nextInt();

        if (!(valor > 3)) {
            System.out.println("Valor lido: " + valor);
        }

        entradaDeDados.close();
    }
}
