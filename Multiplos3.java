import java.util.Scanner;

public class Multiplos3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingresa el número: ");
        int numero = scan.nextInt();

        System.out.println("Múltiplos de 3 entre 1 y " + numero + ":");
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }

        scan.close();

    }
}
