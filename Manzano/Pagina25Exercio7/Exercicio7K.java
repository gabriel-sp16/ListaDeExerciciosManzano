package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7K {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite a cotação atual do dólar (R$): ");
        double cotacao = entradadaDeDados.nextDouble();

        System.out.print("Digite a quantidade de reais disponíveis (R$): ");
        double reais = entradadaDeDados.nextDouble();

        double dolares = reais / cotacao;

        System.out.printf("Valor convertido em dólares: US$ %.2f%n", dolares);

        entradadaDeDados.close();
    }
}
