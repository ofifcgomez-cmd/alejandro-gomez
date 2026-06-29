import java.util.Scanner;

// Esta clase simula las opciones principales de un cajero automatico
public class CajeroAutomatico {
    private String nombreBanco;

    // Constructor del cajero
    public CajeroAutomatico(String nombreBanco) {
        this.nombreBanco = nombreBanco;
    }

    // Metodo principal para iniciar el cajero
    public void iniciar(CuentaBancaria cuenta) {
        Scanner entrada = new Scanner(System.in);
        int intentos = 0;
        boolean acceso = false;

        System.out.println("==============================");
        System.out.println("Bienvenido al cajero " + nombreBanco);
        System.out.println("==============================");

        // Se dan 3 intentos para ingresar el NIP
        while (intentos < 3 && !acceso) {
            System.out.print("Ingresa tu NIP: ");
            int nipIngresado = entrada.nextInt();

            if (cuenta.validarNip(nipIngresado)) {
                acceso = true;
            } else {
                intentos++;
                System.out.println("NIP incorrecto. Intento " + intentos + " de 3");
            }
        }

        if (!acceso) {
            System.out.println("Demasiados intentos. El cajero se cierra.");
            return;
        }

        int opcion;

        // Menu sencillo para probar los metodos
        do {
            System.out.println("\n--- MENU DEL CAJERO ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Mostrar datos de la cuenta");
            System.out.println("5. Cambiar NIP");
            System.out.println("6. Salir");
            System.out.print("Elige una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu saldo es: $" + cuenta.consultarSaldo());
                    break;
                case 2:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = entrada.nextDouble();
                    cuenta.depositar(deposito);
                    break;
                case 3:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = entrada.nextDouble();
                    cuenta.retirar(retiro);
                    break;
                case 4:
                    cuenta.mostrarDatos();
                    break;
                case 5:
                    System.out.print("Escribe tu NIP actual: ");
                    int nipActual = entrada.nextInt();
                    System.out.print("Escribe el nuevo NIP: ");
                    int nuevoNip = entrada.nextInt();
                    cuenta.cambiarNip(nipActual, nuevoNip);
                    break;
                case 6:
                    System.out.println("Gracias por usar el cajero.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
    }
}
