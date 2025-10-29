import java.util.Scanner;

public class ParImparMultiplo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dame un numero: ");
        int numero = sc.nextInt();
        Boolean par = (numero % 2 == 0);
        boolean multiple3 = (numero % 3 == 0);
        StringBuilder sb = new StringBuilder();
        if (par) {
            sb.append("El número es par");
        } else {
            sb.append("El número es impar");
        }
        if (multiple3) {
            sb.append(" y es múltiplo de 3");
        }
        System.out.println(sb);
        sc.close();
    }

}
