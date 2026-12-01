import java.util.Scanner;

public class e9ControlAsistencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contSinAsistencia = 0, contParcial = 0, contCompleta = 0, contExtra = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 241;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 1201;
        double porcSinAsistencia = 0, porcParcial = 0, porcCompleta = 0, porcExtra = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU CONTROL DE ASISTENCIA ===");
                    System.out.println("1. Procesar grupos y horas trabajadas");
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
                    contSinAsistencia = 0;
                    contParcial = 0;
                    contCompleta = 0;
                    contExtra = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 241;
                    mayorGrupo = -1;
                    menorGrupo = 1201;
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos de trabajadores a procesar ");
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
                                    System.out
                                            .println("Ingrese las horas trabajadas (0--240) registro " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 0 && registro <= 240) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro == 0) {
                                            contSinAsistencia = contSinAsistencia + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Sin asistencia (Grupo Nuevo Ingreso - Revisar contrato)");
                                            } else {
                                                System.out.println("Sin asistencia (Grupo Regular - Ausencia total)");
                                            }
                                        } else if (registro <= 80) {
                                            contParcial = contParcial + 1;
                                            if (registro >= 40) {
                                                System.out.println("Jornada Parcial - Medio Tiempo Cumplido");
                                            } else {
                                                System.out.println("Jornada Parcial - Horas Minimas");
                                            }
                                        } else if (registro <= 160) {
                                            contCompleta = contCompleta + 1;
                                            if (i % 2 == 0) {
                                                System.out.println("Jornada Completa (Grupo Par - Turno Vespertino)");
                                            } else {
                                                System.out.println("Jornada Completa (Grupo Impar - Turno Matutino)");
                                            }
                                        } else {
                                            contExtra = contExtra + 1;
                                            if (registro % 40 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Horas Extra - BLOQUE SEMANAL COMPLETO CERTIFICADO");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " horas");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " horas");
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
                        porcSinAsistencia = (contSinAsistencia * 100.0) / contValidos;
                        porcParcial = (contParcial * 100.0) / contValidos;
                        porcCompleta = (contCompleta * 100.0) / contValidos;
                        porcExtra = (contExtra * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcSinAsistencia = 0;
                        porcParcial = 0;
                        porcCompleta = 0;
                        porcExtra = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total de horas trabajadas: " + sumaGeneral + " horas");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Bloques semanales completos certificados: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " horas");
                    System.out.println("MAYOR ASISTENCIA: " + mayorGeneral + " horas");
                    System.out.println("Menor asistencia: " + menorGeneral + " horas");
                    System.out.println("Porcentajes -> Sin asistencia: " + porcSinAsistencia + "% | Parcial: "
                            + porcParcial + "% | Completa: " + porcCompleta + "% | Extra: " + porcExtra + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " hrs) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " hrs)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total de horas trabajadas: " + sumaGeneral + " horas");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Bloques semanales completos certificados: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " horas");
                        System.out.println("MAYOR ASISTENCIA: " + mayorGeneral + " horas");
                        System.out.println("Menor asistencia: " + menorGeneral + " horas");
                        System.out.println("Porcentajes -> Sin asistencia: " + porcSinAsistencia + "% | Parcial: "
                                + porcParcial + "% | Completa: " + porcCompleta + "% | Extra: " + porcExtra + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " hrs) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " hrs)");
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