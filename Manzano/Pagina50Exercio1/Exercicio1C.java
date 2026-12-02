package Manzano.Pagina50Exercio1;

public class Exercicio1C {
    public static void main(String[] args) {
        int i = 1;

        System.out.println("Números divisíveis por 4 menores que 200:");
        do {
            if (i % 4 == 0) {
                System.out.println(i);
            }
            i++;
        } while (i < 200);
    }
}
