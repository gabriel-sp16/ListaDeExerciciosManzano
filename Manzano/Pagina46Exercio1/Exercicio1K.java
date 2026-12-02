package Manzano.Pagina46Exercio1;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio1K {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner entradaDeDados = new Scanner(System.in);

        double areaTotal = 0.0;
        String resposta = "SIM";

        while (!resposta.equalsIgnoreCase("NAO") && !resposta.equalsIgnoreCase("NÃO")) {
            System.out.print("Digite o nome do cômodo: ");
            String comodo = entradaDeDados.nextLine();

            System.out.print("Digite a largura do(a) " + comodo + " (m): ");
            double largura = entradaDeDados.nextDouble();

            System.out.print("Digite o comprimento do(a) " + comodo + " (m): ");
            double comprimento = entradaDeDados.nextDouble();
            entradaDeDados.nextLine(); // Limpa o buffer do teclado

            double areaComodo = largura * comprimento;
            areaTotal += areaComodo;

            System.out.printf("Área do(a) %s: %.2f m²%n", comodo, areaComodo);

            System.out.print("Deseja continuar calculando novos cômodos? (SIM/NAO): ");
            resposta = entradaDeDados.nextLine().trim();
        }

        System.out.printf("Área total acumulada da residência: %.2f m²%n", areaTotal);
        entradaDeDados.close();
    }
}
