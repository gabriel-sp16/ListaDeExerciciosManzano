package Manzano.Pagina41Exercio4;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio4D {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite a nota 1: ");
        double nota01 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 2: ");
        double nota02 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 3: ");
        double nota03 = entradaDeDados.nextDouble();
        System.out.print("Digite a nota 4: ");
        double nota04 = entradaDeDados.nextDouble();

        double media = (nota01 + nota02 + nota03 + nota04) / 4.0;

        if (media >= 7.0) {
            System.out.printf("Aluno APROVADO com média: %.2f%n", media);
        } else {
            System.out.print("Digite a nota do exame: ");
            double exame = entradaDeDados.nextDouble();
            double novaMedia = (media + exame) / 2.0;

            if (novaMedia >= 5.0) {
                System.out.printf("Aluno APROVADO EM EXAME com média: %.2f%n", novaMedia);
            } else {
                System.out.printf("Aluno REPROVADO com média: %.2f%n", novaMedia);
            }
        }

        entradaDeDados.close();
    }
}
