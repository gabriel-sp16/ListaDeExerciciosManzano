package Manzano.Pagina25Exercio7;

import java.util.Scanner;

public class Exercicio7C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o raio da lata: ");
        double raio = sc.nextDouble();

        System.out.print("Digite a altura da lata: ");
        double altura = sc.nextDouble();

        double volume = Math.PI * Math.pow(raio, 2) * altura;

        System.out.printf("O volume da lata é: %.2f%n", volume);
        sc.close();
    }
}
