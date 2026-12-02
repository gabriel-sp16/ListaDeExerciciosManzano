package Manzano.Pagina50Exercio1;

public class Exercicio1G {
    public static void main(String[] args) {
        int i = 1;

        do {
            if (i % 2 != 0) {
                long fatorial = 1;
                int j = 1;
                do {
                    fatorial *= j;
                    j++;
                } while (j <= i);

                System.out.println("Fatorial de " + i + " (" + i + "!) = " + fatorial);
            }
            i++;
        } while (i <= 10);
    }
}
