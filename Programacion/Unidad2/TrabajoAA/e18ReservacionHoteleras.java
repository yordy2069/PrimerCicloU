import java.util.Scanner;

public class e18ReservacionHoteleras {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int huespedes = 0, i, contRegistro, contValidos, contRechazados;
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
                    System.out.println("=== MENU SISTEMA DE RESERVACIONES HOTELERAS ===");
                    System.out.println("Ingrese la cantidad de huespedes a procesar ");
                    huespedes = scanner.nextInt();
                    if (huespedes > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= huespedes; i++) {
                sumaParcial = 0.0f;
                System.out.println("Huesped #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 1 && registro <= 30) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 3) {
                                    if (i == 1) {
                                        System.out.println("Estadia Corta - Huesped Fin de Semana");
                                    } else {
                                        System.out.println("Estadia Corta - Huesped Regular");
                                    }
                                } else if (registro <= 14) {
                                    if (registro >= 7) {
                                        System.out.println("Estadia Media - Paquete Semanal");
                                    } else {
                                        System.out.println("Estadia Media - Tarifa Estandar");
                                    }
                                } else {
                                    if (registro % 7 == 0) {
                                        System.out.println("Estadia Larga - Semanas Completas Multiplo de 7");
                                    } else {
                                        System.out.println("Estadia Larga");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 1 y 30 ");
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
                System.out.println("Total parcial Huesped #" + i + " : " + sumaParcial + " noches");
                System.out.println("Promedio parcial Huesped #" + i + " : " + promParcial + " noches");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en noches " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 5) {
                System.out.println("Clasificacion final: Ocupacion hotelera corta");
            } else if (promGeneral <= 15) {
                System.out.println("Clasificacion final: Ocupacion hotelera moderada");
            } else {
                System.out.println("Clasificacion final: Ocupacion hotelera prolongada");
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