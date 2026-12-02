package Manzano.Pagina50Exercio1;

import java.util.Scanner;

public class Exercicio1J {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o dividendo (inteiro >= 0): ");
        int dividendo = entradaDeDados.nextInt();

        System.out.print("Digite o divisor (inteiro > 0): ");
        int divisor = entradaDeDados.nextInt();

        if (divisor <= 0) {
            System.out.println("O divisor deve ser maior que zero.");
        } else {
            int quociente = 0;
            int resto = dividendo;

            if (resto >= divisor) {
                do {
                    resto -= divisor;
                    quociente++;
                } while (resto >= divisor);
            }

            System.out.println("Resultado inteiro da divisão (quociente): " + quociente);
        }

        entradaDeDados.close();
    }
}
