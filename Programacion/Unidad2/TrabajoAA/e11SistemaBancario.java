import java.util.Scanner;

public class e11SistemaBancario {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int clientes = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1.0f;
            menorGeneral = 10001.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU SISTEMA BANCARIO ===");
                    System.out.println("Ingrese la cantidad de clientes a procesar ");
                    clientes = scanner.nextInt();
                    if (clientes > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= clientes; i++) {
                sumaParcial = 0.0f;
                System.out.println("Cliente #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 0 && registro <= 10000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro < 1000) {
                                    if (registro == 0) {
                                        System.out.println("Cuenta sin saldo");
                                    } else {
                                        System.out.println("Saldo Bajo");
                                    }
                                } else if (registro <= 5000) {
                                    if (registro >= 3000) {
                                        System.out.println("Saldo Medio-Alto");
                                    } else {
                                        System.out.println("Saldo Medio-Bajo");
                                    }
                                } else {
                                    if (registro == 10000) {
                                        System.out.println("Saldo Maximo");
                                    } else {
                                        System.out.println("Saldo Alto");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 0 y 10000 ");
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
                System.out.println("Total parcial Cliente #" + i + " : $" + sumaParcial);
                System.out.println("Promedio parcial Cliente #" + i + " : $" + promParcial);
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en dolares $" + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general $" + promGeneral);
            System.out.println("MAYOR VALOR $" + mayorGeneral);
            System.out.println("Menor valor $" + menorGeneral);

            if (promGeneral == 0) {
                System.out.println("Operacion General: Sin saldo");
            } else if (promGeneral <= 1000) {
                System.out.println("Operacion General: Saldo Bajo");
            } else if (promGeneral <= 5000) {
                System.out.println("Operacion General: Saldo Medio");
            } else {
                System.out.println("Operacion General: Saldo Alto");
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