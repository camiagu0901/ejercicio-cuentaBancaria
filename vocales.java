import java.util.Scanner;

public class vocales {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = scan.nextLine().toLowerCase();

        int contador = 0;

        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        System.out.println("El numero de vocales es: " + contador);
        scan.close();
    }
}
