import java.util.Scanner;

public class e7AdministracionTorneos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contBajo = 0, contIntermedio = 0, contAvanzado = 0, contElite = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 501;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 2501;
        double porcBajo = 0, porcIntermedio = 0, porcAvanzado = 0, porcElite = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU ADMINISTRACION DE TORNEOS DEPORTIVOS ===");
                    System.out.println("1. Procesar grupos y puntuaciones de participantes");
                    System.out.println("2. Consultar nuevamente el informe general");
                    System.out.println("3. Finalizar sistema");
                    System.out.println("Seleccione una opcion (1-3): ");
                    opcionMenu = scanner.nextInt();
                    if (opcionMenu < 1 || opcionMenu > 3) {
                        System.out.println("Error: Opcion fuera de rango (1-3).");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    opcionMenu = 0;
                    scanner.nextLine();
                }
                if (opcionMenu == 1) {
                    sumaGeneral = 0;
                    contValidos = 0;
                    contRechazados = 0;
                    contBajo = 0;
                    contIntermedio = 0;
                    contAvanzado = 0;
                    contElite = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 501;
                    mayorGrupo = -1;
                    menorGrupo = 2501;
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos de participantes a procesar ");
                            grupos = scanner.nextInt();
                            if (grupos > 0) {
                                correcto = true;
                            } else {
                                System.out.println("Error: La cantidad debe ser mayor a 0.");
                            }
                        } catch (Exception e) {
                            System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                            scanner.nextLine();
                        }
                    }
                    // Ciclos anidados de grupos y 5 registros
                    for (i = 1; i <= grupos; i++) {
                        sumaParcial = 0;
                        System.out.println("Grupo #" + i);
                        for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                            registroValido = false;
                            while (!registroValido) {
                                try {
                                    System.out.println("Ingrese la puntuacion obtenida en puntos (0--500) registro "
                                            + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 0 && registro <= 500) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 100) {
                                            contBajo = contBajo + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Desempeno Bajo (Grupo Clasificatorio - Ronda Preliminar)");
                                            } else {
                                                System.out.println("Desempeno Bajo (Grupo Regular)");
                                            }
                                        } else if (registro <= 250) {
                                            contIntermedio = contIntermedio + 1;
                                            if (registro >= 180) {
                                                System.out.println("Desempeno Intermedio - Zona de Repechaje");
                                            } else {
                                                System.out.println("Desempeno Intermedio - Participacion Estandar");
                                            }
                                        } else if (registro <= 400) {
                                            contAvanzado = contAvanzado + 1;
                                            if (i % 2 == 0) {
                                                System.out.println("Desempeno Avanzado (Grupo Par - Llave Nocturna)");
                                            } else {
                                                System.out.println("Desempeno Avanzado (Grupo Impar - Llave Diurna)");
                                            }
                                        } else {
                                            contElite = contElite + 1;
                                            if (registro % 50 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Desempeno Elite - RECORD DE TORNEO CERTIFICADO");
                                            } else {
                                                System.out.println("Desempeno Elite");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " puntos");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " puntos");
                        if (sumaParcial > mayorGrupo) {
                            mayorGrupo = sumaParcial;
                            grupoMayor = i;
                        }
                        if (sumaParcial < menorGrupo) {
                            menorGrupo = sumaParcial;
                            grupoMenor = i;
                        }
                    }
                    if (contValidos > 0) {
                        promGeneral = sumaGeneral / contValidos;
                        porcBajo = (contBajo * 100.0) / contValidos;
                        porcIntermedio = (contIntermedio * 100.0) / contValidos;
                        porcAvanzado = (contAvanzado * 100.0) / contValidos;
                        porcElite = (contElite * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcBajo = 0;
                        porcIntermedio = 0;
                        porcAvanzado = 0;
                        porcElite = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total acumulado de puntuacion: " + sumaGeneral + " puntos");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Records de torneo certificados: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " puntos");
                    System.out.println("MAYOR PUNTUACION: " + mayorGeneral + " puntos");
                    System.out.println("Menor puntuacion: " + menorGeneral + " puntos");
                    System.out.println("Porcentajes -> Bajo: " + porcBajo + "% | Intermedio: " + porcIntermedio
                            + "% | Avanzado: " + porcAvanzado + "% | Elite: " + porcElite + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " pts) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " pts)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total acumulado de puntuacion: " + sumaGeneral + " puntos");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Records de torneo certificados: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " puntos");
                        System.out.println("MAYOR PUNTUACION: " + mayorGeneral + " puntos");
                        System.out.println("Menor puntuacion: " + menorGeneral + " puntos");
                        System.out.println("Porcentajes -> Bajo: " + porcBajo + "% | Intermedio: " + porcIntermedio
                                + "% | Avanzado: " + porcAvanzado + "% | Elite: " + porcElite + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " pts) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " pts)");
                    } else {
                        System.out.println("Aviso: Aun no se han procesado datos. Elija la opcion 1 primero.");
                    }
                }
            } while (opcionMenu != 3);
            do {
                System.out.println("¿Desea reiniciar todo el sistema desde cero? (S/N): ");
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