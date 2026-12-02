package Manzano.Pagina66Exercio1;

public class Exercicio1I {
    public static void main(String[] args) {
        int termoAtual = 1;
        int termoAnterior = 0;

        System.out.println("Série de Fibonacci (15 primeiros termos):");
        for (int i = 1; i <= 15; i++) {
            System.out.print(termoAtual + (i < 15 ? ", " : "\n"));
            int proximo = termoAtual + termoAnterior;
            termoAnterior = termoAtual;
            termoAtual = proximo;
        }
    }
}
