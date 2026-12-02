package Manzano.Pagina46Exercio1;

public class Exercicio1J {
    public static void main(String[] args) {
        int i = 50;
        int somaPares = 0;
        int quantidadePares = 0;

        while (i <= 70) {
            if (i % 2 == 0) {
                somaPares += i;
                quantidadePares++;
            }
            i++;
        }

        double media = (double) somaPares / quantidadePares;

        System.out.println("Soma dos pares entre 50 e 70: " + somaPares);
        System.out.printf("Média aritmética dos pares: %.2f%n", media);
    }
}
