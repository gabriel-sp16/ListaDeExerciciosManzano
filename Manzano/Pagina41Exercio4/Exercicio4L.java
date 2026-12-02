package Manzano.Pagina41Exercio4;

import java.util.Scanner;

public class Exercicio4L {
    public static void main(String[] args) {
        Scanner entradadaDeDados = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = entradadaDeDados.nextLine();

        System.out.print("Digite o sexo (M/F): ");
        String sexo = entradadaDeDados.nextLine().trim().toUpperCase();

        if (sexo.equals("M")) {
            System.out.println("Ilmo Sr. " + nome);
        } else if (sexo.equals("F")) {
            System.out.println("Ilma Sra. " + nome);
        } else {
            System.out.println("Sexo informado inválido.");
        }

        entradadaDeDados.close();
    }
}
