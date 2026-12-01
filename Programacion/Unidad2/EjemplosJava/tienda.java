import java.util.Scanner;

public class tienda {
    /*
     * una pequena tienda desea procesar las ventas realizadas durante el dia para
     * ello se debe realizar lo siguiente
     * para cada venta solicitar:
     * codigo de la venta
     * nombre del cliente
     * nombre del producto vendido
     * cantidad unitaria
     * precio unitario
     * precio total
     * cabe senalar que puede ser varios productos
     * el ingreso de las ventas finalizara cuando se introducsca la palabra "fin"
     * el sistema calculara el total de la venta
     * el total de las ventas del dia
     * cuantas ventas se procesaron
     * Mostras todas las ventas al finalizar el programa
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String codigo, nombreCliente, nombreProducto, repetir = "";
        int cantidad = 0;
        float precioUnitario = 0.0f, precioTotal = 0.0f, totalVentasDia = 0.0f;
        int contadorVentas = 0;
        System.out.println("--- ventas realizadas durante el dia---");
        do {
            System.out.println("Ingrese el codigo de la venta: ");
            codigo = sc.next();
            System.out.println("Ingrese el nombre del cliente: ");
            nombreCliente = sc.next();
            System.out.println("Ingrese el nombre del producto vendido: ");
            nombreProducto = sc.next();
            System.out.println("Ingrese la cantidad unitaria: ");
            cantidad = sc.nextInt();
            System.out.println("Ingrese el precio unitario: ");
            precioUnitario = sc.nextFloat();
            precioTotal = cantidad * precioUnitario;
            totalVentasDia += precioTotal;
            contadorVentas++;
            System.out.printf("El precio total de la venta es: %.2f $ %n ", precioTotal);
            System.out.println("desea finalizar la venta? (fin): ");
            repetir = sc.next();
            sc.nextLine(); // Limpiar el buffer
        } while (!repetir.equalsIgnoreCase("fin"));
        System.out.printf("El total de las ventas del dia es: %.2f%n", totalVentasDia);
        System.out.println("El numero de ventas procesadas es: " + contadorVentas);
        System.out.println("Fin del programa.");
        sc.close();
    }
}
