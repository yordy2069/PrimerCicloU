import java.util.Scanner;

public class e17AdministracionTorneos {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int participantes = 0, i, contRegistro, contValidos, contRechazados;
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
                    System.out.println("=== MENU ADMINISTRACION DE TORNEOS DEPORTIVOS ===");
                    System.out.println("Ingrese la cantidad de participantes a procesar ");
                    participantes = scanner.nextInt();
                    if (participantes > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= participantes; i++) {
                sumaParcial = 0.0f;
                System.out.println("Participante #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 0 && registro <= 500) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 150) {
                                    if (i == 1) {
                                        System.out.println("Desempeno Bajo - Participante Clasificatorio");
                                    } else {
                                        System.out.println("Desempeno Bajo - Participante Regular");
                                    }
                                } else if (registro <= 350) {
                                    if (registro >= 250) {
                                        System.out.println("Desempeno Medio - Zona de Repechaje");
                                    } else {
                                        System.out.println("Desempeno Medio - Participacion Estandar");
                                    }
                                } else {
                                    if (registro % 50 == 0) {
                                        System.out.println("Desempeno Alto - Puntaje Exacto Multiplo de 50");
                                    } else {
                                        System.out.println("Desempeno Alto");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 0 y 500 ");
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
                System.out.println("Total parcial Participante #" + i + " : " + sumaParcial + " puntos");
                System.out.println("Promedio parcial Participante #" + i + " : " + promParcial + " puntos");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en puntos " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 170) {
                System.out.println("Clasificacion final: Desempeno deportivo bajo");
            } else if (promGeneral <= 350) {
                System.out.println("Clasificacion final: Desempeno deportivo moderado");
            } else {
                System.out.println("Clasificacion final: Desempeno deportivo sobresaliente");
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