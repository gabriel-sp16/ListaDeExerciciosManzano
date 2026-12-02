package Manzano.Pagina46Exercio1;

public class Exercicio1E {
    public static void main(String[] args) {
        int expoente = 0;
        long potencia = 1; // Base elevada a 0 é sempre 1

        while (expoente <= 15) {
            System.out.println("3 ^ " + expoente + " = " + potencia);
            potencia *= 3;
            expoente++;
        }
    }
}
