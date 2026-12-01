import java.util.Scanner;

public class e3SistemaTransporte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contCorto = 0, contMedio = 0, contLargo = 0, contExtraLargo = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 501;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 2501;
        double porcCorto = 0, porcMedio = 0, porcLargo = 0, porcExtraLargo = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU SISTEMA DE TRANSPORTE ===");
                    System.out.println("1. Procesar grupos y viajes de conductores");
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
                    contCorto = 0;
                    contMedio = 0;
                    contLargo = 0;
                    contExtraLargo = 0;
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
                            System.out.println("Ingrese la cantidad de grupos de conductores a procesar ");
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
                                    System.out.println(
                                            "Ingrese la distancia recorrida en km (1--500) registro " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 1 && registro <= 500) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 50) {
                                            contCorto = contCorto + 1;
                                            if (i == 1) {
                                                System.out.println("Viaje Corto (Grupo Urbano - Ruta Local)");
                                            } else {
                                                System.out.println("Viaje Corto (Grupo Regular)");
                                            }
                                        } else if (registro <= 200) {
                                            contMedio = contMedio + 1;
                                            if (registro >= 120) {
                                                System.out.println("Viaje Medio - Ruta Intercantonal");
                                            } else {
                                                System.out.println("Viaje Medio - Ruta Periferica");
                                            }
                                        } else if (registro <= 350) {
                                            contLargo = contLargo + 1;
                                            if (i % 2 == 0) {
                                                System.out.println("Viaje Largo (Grupo Par - Turno Nocturno)");
                                            } else {
                                                System.out.println("Viaje Largo (Grupo Impar - Turno Diurno)");
                                            }
                                        } else {
                                            contExtraLargo = contExtraLargo + 1;
                                            if (registro % 50 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println(
                                                        "Viaje Extra Largo - RUTA DE LARGA DISTANCIA CERTIFICADA");
                                            } else {
                                                System.out.println("Viaje Extra Largo");
                                            }
                                        }
                                        if (registro > mayorGeneral) {
                                            mayorGeneral = registro;
                                        }
                                        if (registro < menorGeneral) {
                                            menorGeneral = registro;
                                        }
                                    } else {
                                        System.out.println("Error: El valor debe estar entre 1 y 500 ");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " km");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " km");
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
                        porcCorto = (contCorto * 100.0) / contValidos;
                        porcMedio = (contMedio * 100.0) / contValidos;
                        porcLargo = (contLargo * 100.0) / contValidos;
                        porcExtraLargo = (contExtraLargo * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcCorto = 0;
                        porcMedio = 0;
                        porcLargo = 0;
                        porcExtraLargo = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total recorrido: " + sumaGeneral + " km");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Rutas de larga distancia certificadas: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " km");
                    System.out.println("MAYOR DISTANCIA: " + mayorGeneral + " km");
                    System.out.println("Menor distancia: " + menorGeneral + " km");
                    System.out.println("Porcentajes -> Corto: " + porcCorto + "% | Medio: " + porcMedio + "% | Largo: "
                            + porcLargo + "% | Extra Largo: " + porcExtraLargo + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " km) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " km)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total recorrido: " + sumaGeneral + " km");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Rutas de larga distancia certificadas: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " km");
                        System.out.println("MAYOR DISTANCIA: " + mayorGeneral + " km");
                        System.out.println("Menor distancia: " + menorGeneral + " km");
                        System.out.println("Porcentajes -> Corto: " + porcCorto + "% | Medio: " + porcMedio
                                + "% | Largo: " + porcLargo + "% | Extra Largo: " + porcExtraLargo + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " km) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " km)");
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