import java.util.Scanner;

public class e13SistemaTransporte {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int conductores = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1.0f;
            menorGeneral = 501.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU SISTEMA DE TRANSPORTE ===");
                    System.out.println("Ingrese la cantidad de conductores a procesar ");
                    conductores = scanner.nextInt();
                    if (conductores > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= conductores; i++) {
                sumaParcial = 0.0f;
                System.out.println("Conductor #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 1 && registro <= 500) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 50) {
                                    if (i == 1) {
                                        System.out.println("Viaje Corto - Conductor Principal");
                                    } else {
                                        System.out.println("Viaje Corto - Conductor Regular");
                                    }
                                } else if (registro <= 250) {
                                    if (registro >= 150) {
                                        System.out.println("Viaje Medio - Ruta Intercantonal");
                                    } else {
                                        System.out.println("Viaje Medio - Ruta Local");
                                    }
                                } else {
                                    if (registro % 50 == 0) {
                                        System.out.println("Viaje Largo - Distancia Exacta Multiplo de 50");
                                    } else {
                                        System.out.println("Viaje Largo");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 1 y 500 ");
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
                System.out.println("Total parcial Conductor #" + i + " : " + sumaParcial + " km");
                System.out.println("Promedio parcial Conductor #" + i + " : " + promParcial + " km");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en kilometros " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 100) {
                System.out.println("Clasificacion final: Operacion de corto alcance");
            } else if (promGeneral <= 300) {
                System.out.println("Clasificacion final: Operacion de alcance moderado");
            } else {
                System.out.println("Clasificacion final: Operacion de largo alcance");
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