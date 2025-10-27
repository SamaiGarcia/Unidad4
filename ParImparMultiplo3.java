import java.util.Scanner;

public class ParImparMultiplo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero");
        int numero = sc.nextInt();
        Boolean par = (numero % 2 == 0);
        boolean multiple3 = (numero % 3 == 0);

        if (par && multiple3) {
            System.out.println(par && multiple3);

        } else if (par) {
            System.out.println("par");
        } else {
            System.out.println(multiple3);

        }
    }

}
