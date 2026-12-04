import java.util.Scanner;

public class e12ControlProduccion {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int operarios = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = 9.0f;
            menorGeneral = 2001.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU CONTROL DE PRODUCCION INDUSTRIAL ===");
                    System.out.println("Ingrese la cantidad de operarios a procesar ");
                    operarios = scanner.nextInt();
                    if (operarios > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= operarios; i++) {
                sumaParcial = 0.0f;
                System.out.println("Operario #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 10 && registro <= 2000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro < 500) {
                                    if (registro == 10) {
                                        System.out.println("Cantidad Minima");
                                    } else {
                                        System.out.println("Produccion Baja");
                                    }
                                } else if (registro <= 1500) {
                                    if (registro >= 1000) {
                                        System.out.println("Clasificacion: Produccion Media-Alta");
                                    } else {
                                        System.out.println("Clasificacion: Produccion Media-Baja");
                                    }
                                } else {
                                    if (registro == 2000) {
                                        System.out.println("Clasificacion: Produccion Maxima");
                                    } else {
                                        System.out.println("Clasificacion: Produccion Alta");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 10 y 2000 ");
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
                System.out.println("Total parcial operario #" + i + " : " + sumaParcial);
                System.out.println("Promedio parcial operario #" + i + " : " + promParcial);
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado de unidades Fabricadas " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR produccion " + mayorGeneral);
            System.out.println("Menor produccion " + menorGeneral);

            if (promGeneral <= 500) {
                System.out.println("Produccion General baja");
            } else if (promGeneral <= 1000) {
                System.out.println("Produccion General media");
            } else {
                System.out.println("Produccion General alta");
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