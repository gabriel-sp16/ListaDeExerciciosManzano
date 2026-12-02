package Manzano.Pagina66Exercio1;

public class Exercicio1J {
    public static void main(String[] args) {
        System.out.println("Celsius -> Fahrenheit");

        for (int celsius = 10; celsius <= 100; celsius += 10) {
            double fahrenheit = (9.0 * celsius + 160.0) / 5.0;
            System.out.printf("%d °C   -> %.2f °F%n", celsius, fahrenheit);
        }
    }
}
