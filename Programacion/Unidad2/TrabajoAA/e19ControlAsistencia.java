import java.util.Scanner;

public class e19ControlAsistencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int trabajadores = 0, i, contRegistro, contValidos = 0, contRechazados = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 241;
        double promParcial, promGeneral = 0;
        boolean correcto, registroValido;
        char repetir;
        do {
            // Proceso
            sumaGeneral = 0;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1;
            menorGeneral = 241;
            correcto = false;
            while (correcto == false) {
                try {
                    System.out.println("Ingrese la cantidad de trabajadores a procesar ");
                    trabajadores = scanner.nextInt();
                    if (trabajadores > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }
            for (i = 1; i <= trabajadores; i++) {
                sumaParcial = 0;
                System.out.println("Trabajador #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextDouble();
                            if (registro >= 0 && registro <= 240) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro == 0) {
                                    if (i == 1) {
                                        System.out.println("Sin asistencia - Trabajador Nuevo Ingreso");
                                    } else {
                                        System.out.println("Sin asistencia - Trabajador Regular");
                                    }
                                } else if (registro <= 80) {
                                    if (registro >= 40) {
                                        System.out.println("Jornada Parcial - Medio Tiempo Cumplido");
                                    } else {
                                        System.out.println("Jornada Parcial - Horas Minimas");
                                    }
                                } else if (registro <= 160) {
                                    if (i % 2 == 0) {
                                        System.out.println("Jornada Completa - Turno Vespertino");
                                    } else {
                                        System.out.println("Jornada Completa - Turno Matutino");
                                    }
                                } else {
                                    if (registro % 40 == 0) {
                                        System.out.println("Horas Extra - Bloque Semanal Multiplo de 40");
                                    } else {
                                        System.out.println("Horas Extra");
                                    }
                                }
                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 0 y 240 ");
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
                System.out.println("Total parcial Trabajador #" + i + " : " + sumaParcial + " horas");
                System.out.println("Promedio parcial Trabajador #" + i + " : " + promParcial + " horas");
            }
            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en horas " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);
            if (promGeneral <= 60) {
                System.out.println("Clasificacion final: Asistencia laboral baja");
            } else if (promGeneral <= 160) {
                System.out.println("Clasificacion final: Asistencia laboral regular");
            } else {
                System.out.println("Clasificacion final: Asistencia laboral alta");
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