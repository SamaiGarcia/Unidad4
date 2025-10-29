import java.util.Scanner;

public class TermometroHumano {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce la temperatura en °C: ");
        double temperatura = scanner.nextDouble();

        String categoria;

        if (temperatura < 0) {
            categoria = "Muy frío";
        } else if (temperatura <= 10) {
            categoria = "Frío";
        } else if (temperatura <= 20) {
            categoria = "Templado";
        } else if (temperatura <= 30) {
            categoria = "Calorcito";
        } else {
            categoria = "Calorazo";
        }

        System.out.println("Clasificación: " + categoria);
    }
}

