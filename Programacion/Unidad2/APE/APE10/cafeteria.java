import java.util.Scanner;

public class cafeteria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definir variables
        int opcionMenu, clientes = 0, registrocafe = 0, registroSandwich = 0, registroJugo = 0;
        boolean datosProcesados;
        float total = 0.0f, totalventas = 0.0f;
        String nombreCliente = "", respuesta = "", exit = "";
        do {
            opcionMenu = 0;
            System.out.println("---------------------------");
            System.out.println("Bienvenido a la cafetería");
            System.out.println("---------------------------");
            System.out.println("1. Ingresar la cantidad de Clientes:");
            clientes = scanner.nextInt();
            for (int i = 1; i <= clientes; i++) {
                try {
                    System.out.println("Cliente " + i);
                    System.out.print("Ingrese el nombre del cliente: ");
                    nombreCliente = scanner.next();

                    // Si el texto contiene algún dígito (0-9), forzamos el salto al catch
                    if (nombreCliente.matches(".*\\d.*")) {
                        // match() devuelve true si el nombre contiene algún dígito, lo que indica que
                        // no es un nombre válido. En ese caso
                        throw new Exception();// genera un erro en el sistema
                    }

                } catch (Exception e) {
                    System.out.println("Error al ingresar el nombre del cliente. Por favor, inténtelo de nuevo.");
                    scanner.nextLine(); // Limpiar el buffer del scanner
                    i--; // Decrementar el contador para repetir la iteración
                    continue; // Saltar a la siguiente iteración del bucle
                }
                // Procesar pedido para cada cliente
                datosProcesados = false;
                while (datosProcesados == false) {
                    System.out.println("Que producto va a ingresar( (1 = Café, 2 = Sándwich, 3 = Jugo natural). ");
                    opcionMenu = scanner.nextInt();
                    try {
                        if (opcionMenu < 1 || opcionMenu > 3) {
                            throw new Exception("Opción no válida. Por favor, ingrese un número entre 1 y 3.");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                        continue; // Saltar a la siguiente iteración del bucle
                    }
                    switch (opcionMenu) {

                        case 1:
                            System.out.print("--Café--: ");
                            System.out.println("Ingrese la cantidad de tazas de café: ");
                            registrocafe = scanner.nextInt();
                            break;
                        case 2:
                            System.out.print("--Sándwich--: ");
                            System.out.println("Ingrese la cantidad de sándwiches: ");
                            registroSandwich = scanner.nextInt();
                            break;
                        case 3:
                            System.out.println("--Jugo natural--: ");
                            System.out.println("Ingrese la cantidad de jugos naturales: ");
                            registroJugo = scanner.nextInt();
                            break;

                        default:
                            break;
                    }
                    System.out.println("¿Desea procesar otro pedido para este cliente? (si/no): ");
                    respuesta = scanner.next();
                    if (respuesta.equalsIgnoreCase("no"))
                        datosProcesados = true;
                }
                total += (registrocafe * 1.5f) + (registroSandwich * 2.5f) + (registroJugo * 2.0f);
                totalventas += total;
                System.out.println("Pedido procesado para el cliente: " + nombreCliente);
                System.out.println("Total a pagar: $" + total);
                total = 0.0f;// Reiniciar total para el siguiente cliente
            }
            System.out.println("Total recaudado de ventas: $" + totalventas);
            System.out.print("Desea salir del programa? si/no ");
            exit = scanner.next();

        } while (!exit.equals("si"));
        System.out.println("Gracias por usar el programa de la cafetería. ¡Hasta luego!");
        scanner.close();
    }
}
