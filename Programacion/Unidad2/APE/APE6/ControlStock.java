import java.util.Scanner;

public class ControlStock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Declaración e inicialización de variables
        int stockActual, stockSeguridad, tiempoReposicion = 0, resto, diasReales = 0;
        float ventasDiarias, puntoReorden, diasRestantes, factor = 0.0f;
        String proveedor = "";
        int diasReposicionLocal = 3;
        int diasReposicionImportado = 15;
        // Ingresar datos
        System.out.println("Ingrese el stock actual:");
        stockActual = scanner.nextInt();
        System.out.println("Ingrese el promedio de ventas diarias:");
        ventasDiarias = scanner.nextFloat();
        System.out.println("Ingrese el stock de seguridad:");
        stockSeguridad = scanner.nextInt();
        System.out.println("Ingrese el nombre del proveedor (local/importado):");
        proveedor = scanner.next();
        // 3. Proceso
        if (proveedor.equalsIgnoreCase("local")) {
            factor = 1.0f;
            tiempoReposicion = diasReposicionLocal;
        } else if (proveedor.equalsIgnoreCase("importado")) {
            factor = 2.0f;
            tiempoReposicion = diasReposicionImportado;
        } else {
            System.out.println("Error");
            scanner.close();
            System.exit(1);
        }
        puntoReorden = (ventasDiarias * tiempoReposicion) + stockSeguridad;
        if (stockActual <= puntoReorden) {
            System.out.println("Se necesita pedido, stock actual es crítico");
        } else {
            System.out.println("Stock suficiente, cubre la demanda esperada");
        }
        diasRestantes = stockActual / ventasDiarias;
        resto = stockActual % (int) ventasDiarias;
        diasReales = (int) (diasRestantes * factor);
        if (diasRestantes <= diasReales) {
            System.out.println("El stock se acabará en " + diasReales + " días");
        } else {
            System.out.println("Tiene margen suficiente, le sobran " + diasReales + " días");
        }
        // 4. Presentar datos ingresados
        System.out.println("Stock actual: " + stockActual);
        System.out.printf("Ventas diarias promedio: %.2f\n", ventasDiarias);
        System.out.println("Stock de seguridad: " + stockSeguridad);
        System.out.println("Proveedor seleccionado: " + proveedor);
        System.out.println("Días de reposición: " + tiempoReposicion);
        System.out.printf("Punto de reorden: %.2f\n", puntoReorden);
        System.out.println("El resto es: " + resto);
        scanner.close();
    }
}
