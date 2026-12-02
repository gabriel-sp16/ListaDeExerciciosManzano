package Manzano.Pagina46Exercio1;

public class Exercicio1B {
    public static void main(String[] args) {
        int i = 1;
        int soma = 0;

        while (i <= 100) {
            soma += i;
            i++;
        }

        System.out.println("A soma dos 100 primeiros números inteiros é: " + soma);
    }
}
