import java.util.Scanner;

public class e11SistemaBancario {
    public static void main(String[] args) {
        // Activa el lector de teclado
        Scanner scanner = new Scanner(System.in);
        int clientes = 0, i, contRegistro, contValidos, contRechazados;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        do {
            // Inicializamos los acumuladores y contadores generales en 0 cada vez que
            // inicia una ejecución
            sumaGeneral = 0;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1;
            menorGeneral = 10001; // Cualquier dato válido les gana
            correcto = false;

            // Validamos la cantidad de clientes (Mientras + Intentar/Capturar)
            while (correcto == false) {
                try {
                    System.out.println("Ingrese la cantidad de clientes a procesar: ");
                    clientes = scanner.nextInt();
                    if (clientes > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto: solo valores numericos!!");
                    scanner.nextLine();
                }
            }

            // BLOQUE 2 (Los ciclos anidados de clientes y 2 registros)
            for (i = 1; i <= clientes; i++) {
                sumaParcial = 0;
                System.out.println("\nCliente #" + i);

                for (contRegistro = 1; contRegistro <= 2; contRegistro++) { // <-- Ajustado a 2 registros
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar #" + contRegistro + " (0 - 10000): ");
                            registro = scanner.nextDouble();

                            if (registro >= 0 && registro <= 10000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;

                                // Clasificación individual
                                System.out.println("-- Clasificacion del registro --");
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
                                        System.out.println("Saldo Máximo");
                                    } else {
                                        System.out.println("Saldo Alto");
                                    }
                                }

                                // Mayor y menor valor
                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 0 y 10000.");
                                contRechazados = contRechazados + 1;
                            }
                        } catch (Exception e) {
                            System.out.println("Dato Incorrecto: solo valores numericos!!");
                            scanner.next();
                            contRechazados = contRechazados + 1;
                        }
                    }
                }

                promParcial = sumaParcial / 2; // <-- Dividido entre 2
                System.out.println("Total parcial Cliente #" + i + " : $" + sumaParcial);
                System.out.println("Promedio parcial Cliente #" + i + " : $" + promParcial);
            }

            // Bloque 3: Informe General
            promGeneral = sumaGeneral / contValidos;
            System.out.println("\n=== INFORME GENERAL ===");
            System.out.println("Total procesado en dolares: $" + sumaGeneral);
            System.out.println("Cantidad de registros validos: " + contValidos);
            System.out.println("Cantidad de registros rechazados: " + contRechazados);
            System.out.println("Promedio general: $" + promGeneral);
            System.out.println("MAYOR VALOR: $" + mayorGeneral);
            System.out.println("Menor valor: $" + menorGeneral);

            System.out.println("-- Clasificacion Final --");
            if (promGeneral == 0) {
                System.out.println("Operación General: Sin saldo");
            } else if (promGeneral <= 1000) {
                System.out.println("Operación General: Saldo Bajo");
            } else if (promGeneral <= 5000) {
                System.out.println("Operación General: Saldo Medio");
            } else {
                System.out.println("Operación General: Saldo Alto");
            }

            // Validar si desea repetir el procesamiento
            do {
                System.out.println("\n¿Desea realizar otro procesamiento completo? (S/N): ");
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