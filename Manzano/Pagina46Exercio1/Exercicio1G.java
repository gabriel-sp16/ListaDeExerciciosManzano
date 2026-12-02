package Manzano.Pagina46Exercio1;

public class Exercicio1G {
    public static void main(String[] args) {
        int termoAtual = 1;
        int termoAnterior = 0;
        int contador = 1;

        System.out.println("Série de Fibonacci (15 primeiros termos):");
        while (contador <= 15) {
            System.out.print(termoAtual + (contador < 15 ? ", " : "\n"));
            int proximo = termoAtual + termoAnterior;
            termoAnterior = termoAtual;
            termoAtual = proximo;
            contador++;
        }
    }
}
