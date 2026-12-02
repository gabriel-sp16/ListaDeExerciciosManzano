package Manzano.Pagina50Exercio1;

public class Exercicio1D {
    public static void main(String[] args) {
        int quadro = 1;
        double graosNoQuadro = 1.0;
        double somatorioGraos = 0.0;

        do {
            somatorioGraos += graosNoQuadro;
            graosNoQuadro *= 2.0;
            quadro++;
        } while (quadro <= 64);

        System.out.printf("Total de grãos de trigo no tabuleiro: %.0f%n", somatorioGraos);
    }
}
