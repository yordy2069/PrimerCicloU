import java.util.Scanner;

public class e14GestionBiblioteca {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int lectores = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1.0f;
            menorGeneral = 31.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU GESTION DE BIBLIOTECA ===");
                    System.out.println("Ingrese la cantidad de lectores a procesar ");
                    lectores = scanner.nextInt();
                    if (lectores > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= lectores; i++) {
                sumaParcial = 0.0f;
                System.out.println("Lector #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 0 && registro <= 30) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro == 0) {
                                    if (i == 1) {
                                        System.out.println("Sin prestamos - Lector Nuevo");
                                    } else {
                                        System.out.println("Sin prestamos - Lector Regular");
                                    }
                                } else if (registro <= 15) {
                                    if (registro >= 8) {
                                        System.out.println("Prestamo Moderado - Lectura Activa");
                                    } else {
                                        System.out.println("Prestamo Bajo - Lectura Inicial");
                                    }
                                } else {
                                    if (registro % 5 == 0) {
                                        System.out.println("Prestamo Alto - Lector Destacado Multiplo de 5");
                                    } else {
                                        System.out.println("Prestamo Alto");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 0 y 30 ");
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
                System.out.println("Total parcial Lector #" + i + " : " + sumaParcial + " libros");
                System.out.println("Promedio parcial Lector #" + i + " : " + promParcial + " libros");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en libros " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 5) {
                System.out.println("Clasificacion final: Demanda bibliografica baja");
            } else if (promGeneral <= 18) {
                System.out.println("Clasificacion final: Demanda bibliografica moderada");
            } else {
                System.out.println("Clasificacion final: Demanda bibliografica alta");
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