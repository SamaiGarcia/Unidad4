import java.util.*;

public class Semaforo {

    public static String accionSemaforoIf(String color) {

        if (color == null || color.trim().isEmpty()) {
            return "Color no";
        }
        if (color.equals("Rojo")) {
            return "Para";
        }

        else if (color.equals("Amarillo")) {
            return "Atento";
        }

        else if (color.equals("Verde")) {
            return "Pasa";

        } else {
            return "color invalido";

        }
    }

    public static String accionSemaforoSwitch(String color) {
        if (color == null || color.trim().isEmpty()) {
            return "Color no";
        }
        switch (color.toLowerCase()) {
            case "Rojo":
                return "Para";
            case "Amarillo":
                return "Atemto";
            case "Verde":
                return "Pasa";
            default:
                return "color invalido";

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introducce un color");
        String color = sc.nextLine();
        String semoforoif = accionSemaforoIf(color);
        System.out.println("cuando es if: " + semoforoif);

        String semaforoSwich = accionSemaforoSwitch(color);
        System.out.println("cuando es swich: " + semaforoSwich);

        // Pedir color al usuario usando Scanner
        // Llamar a método accionSemaforoIf

        // Mostrar por pantalla (System.out) el resultado

        // Llamar a método accionSemaforoSwitch
        // Mostrar por pantalla (System.out) el resultado

    }
}
