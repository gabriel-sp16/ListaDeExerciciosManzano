package Manzano.Pagina41Exercio4;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio4C {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite a nota 1: ");
        double n1 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 2: ");
        double n2 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 3: ");
        double n3 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 4: ");
        double n4 = entradaDeDados.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4.0;

        if (media >= 5.0) {
            System.out.printf("Aluno APROVADO com média: %.2f%n", media);
        } else {
            System.out.printf("Aluno REPROVADO com média: %.2f%n", media);
        }

        entradaDeDados.close();
    }
}
