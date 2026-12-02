package Manzano.Pagina46Exercio1;

public class Exercicio1H {
    public static void main(String[] args) {
        int celsius = 10;

        System.out.println("Celsius -> Fahrenheit");
        while (celsius <= 100) {
            double fahrenheit = (9.0 * celsius + 160.0) / 5.0;
            System.out.printf("%d °C   -> %.2f °F%n", celsius, fahrenheit);
            celsius += 10;
        }
    }
}
