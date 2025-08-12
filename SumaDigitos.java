import java.util.Scanner;

public class SumaDigitos {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("ingresa un múmero: ");
        int numero = scan.nextInt();
        int suma = 0;

        while (numero != 0) {
            suma += numero % 10;
            numero /= 10;
        }

        System.out.println("la suma de los dígitos es:" + suma);

        scan.close();

    }

}
