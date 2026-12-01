import java.util.Scanner;

public class e20SistemaFacturacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int facturas = 0, i, contRegistro, contValidos = 0, contRechazados = 0;
        double registro = 0, impuesto = 0, sumaImpuestos = 0, sumaParcial, sumaGeneral = 0;
        double mayorGeneral = -1, menorGeneral = 10001, promParcial, promGeneral = 0;
        boolean correcto, registroValido;
        char repetir;
        do {
            // Proceso
            sumaGeneral = 0;
            sumaImpuestos = 0;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1;
            menorGeneral = 10001;
            correcto = false;
            while (correcto == false) {
                try {
                    System.out.println("Ingrese la cantidad de facturas a procesar ");
                    facturas = scanner.nextInt();
                    if (facturas > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }
            for (i = 1; i <= facturas; i++) {
                sumaParcial = 0;
                System.out.println("Factura #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextDouble();
                            if (registro >= 1 && registro <= 10000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                impuesto = registro * 0.15;
                                sumaImpuestos = sumaImpuestos + impuesto;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 500) {
                                    if (i == 1) {
                                        System.out
                                                .println("Factura Minima - Consumidor Final (IVA: $" + impuesto + ")");
                                    } else {
                                        System.out.println("Factura Minima - Regular (IVA: $" + impuesto + ")");
                                    }
                                } else if (registro <= 3000) {
                                    if (registro >= 1500) {
                                        System.out.println(
                                                "Factura Estandar - Aplica Retencion (IVA: $" + impuesto + ")");
                                    } else {
                                        System.out.println("Factura Estandar - Sin Retencion (IVA: $" + impuesto + ")");
                                    }
                                } else {
                                    if (registro % 1000 == 0) {
                                        System.out.println("Factura Corporativa - Monto Exacto Multiplo de 1000 (IVA: $"
                                                + impuesto + ")");
                                    } else {
                                        System.out.println("Factura Corporativa (IVA: $" + impuesto + ")");
                                    }
                                }
                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 1 y 10000 ");
                                contRechazados = contRechazados + 1;
                            }
                        } catch (Exception e) {
                            System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                            scanner.nextLine();
                            contRechazados = contRechazados + 1;
                        }
                    }
                }
                // Presentacion parcial
                promParcial = sumaParcial / 5;
                System.out.println("Total parcial Factura #" + i + " : $" + sumaParcial);
                System.out.println("Promedio parcial Factura #" + i + " : $" + promParcial);
            }
            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en dolares $" + sumaGeneral);
            System.out.println("Total impuestos calculados (15%) $" + sumaImpuestos);
            System.out.println("Total general con impuestos $" + (sumaGeneral + sumaImpuestos));
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general $" + promGeneral);
            System.out.println("MAYOR VALOR $" + mayorGeneral);
            System.out.println("Menor valor $" + menorGeneral);
            if (promGeneral <= 1000) {
                System.out.println("Clasificacion final: Facturacion comercial baja");
            } else if (promGeneral <= 5000) {
                System.out.println("Clasificacion final: Facturacion comercial moderada");
            } else {
                System.out.println("Clasificacion final: Facturacion comercial corporativa");
            }
            do {
                System.out.println("¿Desea realizar otro procesamiento completo? (S/N): ");
                repetir = scanner.next().toUpperCase().charAt(0);
                if (repetir != 'S' && repetir != 'N') {
                    System.out.println("Error: Solo puede ingresar S o N.");
                }
            } while (repetir != 'S' && repetir != 'N');
        } while (repetir == 'S');
        System.out.println("Programa finalizado.");
        scanner.close();
    }
}