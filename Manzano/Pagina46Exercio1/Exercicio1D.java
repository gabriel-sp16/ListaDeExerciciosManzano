package Manzano.Pagina46Exercio1;

public class Exercicio1D {
    public static void main(String[] args) {
        int i = 0;

        System.out.println("Números ímpares de 0 a 20:");
        while (i <= 20) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}