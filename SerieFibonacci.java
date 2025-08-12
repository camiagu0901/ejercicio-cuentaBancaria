import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = scan.nextInt();

        int a = 0, b = 1;

        for (int i = 0; i < numero; i++) {
            System.out.print(a + " ");
            int siguente = a + b;
            a = b;
            b = siguente;
        }

        scan.close();

    }
}
