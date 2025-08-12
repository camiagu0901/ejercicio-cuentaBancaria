import java.util.Scanner;

public class ContarDigitos {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = scan.nextInt();
        int cantidad = 0;

        if (numero == 0) {
            cantidad = 1;
        } else {
            numero = Math.abs(numero); // Para contar bien si es negativo
            while (numero > 0) {
                numero /= 10;
                cantidad++;
            }
        }

        System.out.println("El número tiene " + cantidad + " dígitos.");

        scan.close();

    }

}
