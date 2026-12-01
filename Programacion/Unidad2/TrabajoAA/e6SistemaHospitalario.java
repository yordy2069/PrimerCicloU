import java.util.Scanner;

public class e6SistemaHospitalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contLeve = 0, contModerado = 0, contUrgente = 0, contCritico = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 101;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 501;
        double porcLeve = 0, porcModerado = 0, porcUrgente = 0, porcCritico = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU SISTEMA HOSPITALARIO ===");
                    System.out.println("1. Procesar grupos y registros medicos de pacientes");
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
                    contLeve = 0;
                    contModerado = 0;
                    contUrgente = 0;
                    contCritico = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 101;
                    mayorGrupo = -1;
                    menorGrupo = 501;
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos de pacientes a procesar ");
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
                                    System.out.println("Ingrese el nivel de prioridad en puntos (1--100) registro "
                                            + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 1 && registro <= 100) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 25) {
                                            contLeve = contLeve + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Prioridad Leve (Grupo Triaje Inicial - Consulta Externa)");
                                            } else {
                                                System.out.println("Prioridad Leve (Grupo Regular)");
                                            }
                                        } else if (registro <= 50) {
                                            contModerado = contModerado + 1;
                                            if (registro >= 40) {
                                                System.out.println("Prioridad Moderada - Observacion Preventiva");
                                            } else {
                                                System.out.println("Prioridad Moderada - Atencion Estandar");
                                            }
                                        } else if (registro <= 80) {
                                            contUrgente = contUrgente + 1;
                                            if (i % 2 == 0) {
                                                System.out.println("Prioridad Urgente (Grupo Par - Guardia Nocturna)");
                                            } else {
                                                System.out.println("Prioridad Urgente (Grupo Impar - Guardia Diurna)");
                                            }
                                        } else {
                                            contCritico = contCritico + 1;
                                            if (registro % 10 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Prioridad Critica - CODIGO ROJO INMEDIATO");
                                            } else {
                                                System.out.println("Prioridad Critica");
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
                        porcLeve = (contLeve * 100.0) / contValidos;
                        porcModerado = (contModerado * 100.0) / contValidos;
                        porcUrgente = (contUrgente * 100.0) / contValidos;
                        porcCritico = (contCritico * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcLeve = 0;
                        porcModerado = 0;
                        porcUrgente = 0;
                        porcCritico = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total acumulado de prioridad: " + sumaGeneral + " puntos");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Pacientes en Codigo Rojo inmediato: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " puntos");
                    System.out.println("MAYOR PRIORIDAD: " + mayorGeneral + " puntos");
                    System.out.println("Menor prioridad: " + menorGeneral + " puntos");
                    System.out.println("Porcentajes -> Leve: " + porcLeve + "% | Moderada: " + porcModerado
                            + "% | Urgente: " + porcUrgente + "% | Critica: " + porcCritico + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " pts) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " pts)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total acumulado de prioridad: " + sumaGeneral + " puntos");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Pacientes en Codigo Rojo inmediato: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " puntos");
                        System.out.println("MAYOR PRIORIDAD: " + mayorGeneral + " puntos");
                        System.out.println("Menor prioridad: " + menorGeneral + " puntos");
                        System.out.println("Porcentajes -> Leve: " + porcLeve + "% | Moderada: " + porcModerado
                                + "% | Urgente: " + porcUrgente + "% | Critica: " + porcCritico + "%");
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