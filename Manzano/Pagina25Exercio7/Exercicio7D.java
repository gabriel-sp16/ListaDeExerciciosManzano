package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7D {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);

        System.out.print("Digite o tempo gasto na viagem (em horas): ");
        double tempo = entradaDeDados.nextDouble();

        System.out.print("Digite a velocidade média (em km/h): ");
        double velocidade = entradaDeDados.nextDouble();

        double distancia = tempo * velocidade;
        double litrosUsados = distancia / 12.0;

        System.out.printf("Velocidade média: %.2f km/h%n", velocidade);
        System.out.printf("Tempo gasto: %.2f h%n", tempo);
        System.out.printf("Distância percorrida: %.2f km%n", distancia);
        System.out.printf("Quantidade de litros utilizada: %.2f L%n", litrosUsados);

        entradaDeDados.close();
    }
}
