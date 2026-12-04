import java.util.Scanner;

public class e16SistemaHospitalario {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int pacientes = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1.0f;
            menorGeneral = 101.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU SISTEMA HOSPITALARIO ===");
                    System.out.println("Ingrese la cantidad de pacientes a procesar ");
                    pacientes = scanner.nextInt();
                    if (pacientes > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= pacientes; i++) {
                sumaParcial = 0.0f;
                System.out.println("Paciente #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 1 && registro <= 100) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 30) {
                                    if (i == 1) {
                                        System.out.println("Prioridad Leve - Paciente Triaje Inicial");
                                    } else {
                                        System.out.println("Prioridad Leve - Paciente Regular");
                                    }
                                } else if (registro <= 70) {
                                    if (registro >= 50) {
                                        System.out.println("Prioridad Moderada - Observacion Medica");
                                    } else {
                                        System.out.println("Prioridad Moderada - Consulta General");
                                    }
                                } else {
                                    if (registro % 10 == 0) {
                                        System.out.println("Prioridad Alta - Emergencia Critica Multiplo de 10");
                                    } else {
                                        System.out.println("Prioridad Alta");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 1 y 100 ");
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
                System.out.println("Total parcial Paciente #" + i + " : " + sumaParcial + " puntos");
                System.out.println("Promedio parcial Paciente #" + i + " : " + promParcial + " puntos");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en puntos " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 35) {
                System.out.println("Clasificacion final: Nivel de atencion hospitalaria leve");
            } else if (promGeneral <= 70) {
                System.out.println("Clasificacion final: Nivel de atencion hospitalaria moderado");
            } else {
                System.out.println("Clasificacion final: Nivel de atencion hospitalaria critico");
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