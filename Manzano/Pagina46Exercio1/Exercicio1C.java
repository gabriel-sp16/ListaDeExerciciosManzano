package Manzano.Pagina46Exercio1;

public class Exercicio1C {
    public static void main(String[] args) {
        int i = 1;
        int somaPares = 0;

        while (i <= 500) {
            if (i % 2 == 0) {
                somaPares += i;
            }
            i++;
        }

        System.out.println("O somatório dos valores pares de 1 a 500 é: " + somaPares);
    }
}
