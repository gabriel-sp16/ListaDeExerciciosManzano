package Manzano.Pagina25Exercio7;

import java.util.Scanner;

class Exercicio7E {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o valor original da prestação: ");
        double valor = entradadaDeDados.nextDouble();

        System.out.print("Digite a taxa de juros (%): ");
        double taxa = entradadaDeDados.nextDouble();

        System.out.print("Digite o tempo de atraso: ");
        double tempo = entradadaDeDados.nextDouble();

        double prestacao = valor + (valor * (taxa / 100.0) * tempo);

        System.out.printf("Valor da prestação em atraso: R$ %.2f%n", prestacao);

        entradadaDeDados.close();
    }
}
