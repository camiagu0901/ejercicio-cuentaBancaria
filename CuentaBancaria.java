import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private int saldo;

    public CuentaBancaria(String titular, String numeroCuenta, int saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("Titular " + titular);
        System.out.println("numero de cuenta" + numeroCuenta);
        System.out.println("saldo disponible" + saldo);
    }

    public void depositar(int monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depositó $" + monto);
            System.out.println("el saldo total es de:" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor");
        }
    }

    public void retirar(int monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiró $" + monto);
            System.out.println("El saldo total con el retiro es de:" + saldo);
        } else {
            System.out.println("Saldo insuficiente o monto inválido");
        }
    }

    public void transferir(CuentaBancaria cuentaDestino, int monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            cuentaDestino.depositar(monto);
            System.out.println("Transfirió $" + monto + " a la cuenta " + cuentaDestino.numeroCuenta);
            System.out.println("la cuenta1 quedó con un saldo de:" + saldo);
        } else {
            System.out.println("Saldo insuficiente o monto inválido para realizar la transferencia");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el titular de la cuenta: ");
        String titular = scanner.nextLine();
        System.out.print("Ingrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        System.out.print("Ingrese el saldo inicial: ");
        int saldo = scanner.nextInt();

        System.out.print("Ingrese el titular de la cuenta 2: ");
        String titular2 = scanner.nextLine();
        System.out.print("Ingrese el número de cuenta 2: ");
        String numeroCuenta2 = scanner.nextLine();
        System.out.print("Ingrese el saldo inicial 2: ");
        int saldo2 = scanner.nextInt();

        CuentaBancaria cuenta1 = new CuentaBancaria(titular, numeroCuenta, saldo);

        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numeroCuenta2, saldo2);

        System.out.println(cuenta1);
        System.out.println(cuenta2);

        cuenta1.depositar(150000);

        cuenta1.retirar(50000);

        cuenta1.transferir(cuenta2, 50000);
    }

}