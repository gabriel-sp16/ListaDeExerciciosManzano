package Manzano.Pagina50Exercio1;

public class Exercicio1B {
    public static void main(String[] args) {
        int i = 1;
        int somaPares = 0;

        do {
            if (i % 2 == 0) {
                somaPares += i;
            }
            i++;
        } while (i <= 500);

        System.out.println("Somatório dos valores pares de 1 a 500: " + somaPares);
    }
}
