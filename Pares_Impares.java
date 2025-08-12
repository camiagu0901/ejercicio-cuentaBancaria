import java.util.Scanner;

public class Pares_Impares {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int pares = 0, impares = 0;

        System.out.println("Ingresa 10 números:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numero = scan.nextInt();
            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);

        scan.close();

    }
}
