import java.util.Scanner;

public class DiaDeLaSemana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce un número del 1 al 7: ");
        int numeroDia = scanner.nextInt();

        String nombreDia = switch (numeroDia) {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miércoles";
            case 4 -> "Jueves";
            case 5 -> "Viernes";
            case 6 -> "Sábado";
            case 7 -> "Domingo";
            default -> "Número inválido";
        };

        System.out.println("Día correspondiente: " + nombreDia);

        scanner.close();
    }
}
