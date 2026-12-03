package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7J {
    public static void main(String[] args) {
        Scanner entradadDeDados = new Scanner(System.in);

        System.out.print("Digite a cotação atual do dólar (R$): ");
        double cotacao = entradadDeDados.nextDouble();

        System.out.print("Digite a quantidade de dólares disponíveis (US$): ");
        double dolares = entradadDeDados.nextDouble();

        double reais = dolares * cotacao;

        System.out.printf("Valor convertido em reais: R$ %.2f%n", reais);

        entradadDeDados.close();
    }
}
