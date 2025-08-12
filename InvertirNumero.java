import java.util.Scanner;

public class InvertirNumero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("ingresa un número: ");
        int numero = scan.nextInt();
        int invertir = 0;

        while (numero != 0) {
            invertir = invertir * 10 + numero % 10;
            numero /= 10;
        }

        System.out.println("numero invertido: " + invertir);

        scan.close();

    }
}
