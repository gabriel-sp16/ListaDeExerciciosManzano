package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7H {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o comprimento da caixa: ");
        double comprimento = entradadaDeDados.nextDouble();

        System.out.print("Digite a largura da caixa: ");
        double largura = entradadaDeDados.nextDouble();

        System.out.print("Digite a altura da caixa: ");
        double altura = entradadaDeDados.nextDouble();

        double volume = comprimento * largura * altura;

        System.out.printf("O volume da caixa retangular é: %.2f%n", volume);

        entradadaDeDados.close();
    }
}
