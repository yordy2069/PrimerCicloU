import java.util.Scanner;

public class e8ReservacionHoteleras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contCorta = 0, contMedia = 0, contLarga = 0, contExtendida = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 31;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 151;
        double porcCorta = 0, porcMedia = 0, porcLarga = 0, porcExtendida = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU RESERVACIONES HOTELERAS ===");
                    System.out.println("1. Procesar grupos y reservaciones de huespedes");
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
                    contCorta = 0;
                    contMedia = 0;
                    contLarga = 0;
                    contExtendida = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 31;
                    mayorGrupo = -1;
                    menorGrupo = 151;
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos de huespedes a procesar ");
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
                                            .println("Ingrese las noches reservadas (1--30) registro " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 1 && registro <= 30) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 3) {
                                            contCorta = contCorta + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Estadia Corta (Grupo Fin de Semana - Tarifa Express)");
                                            } else {
                                                System.out.println("Estadia Corta (Grupo Regular)");
                                            }
                                        } else if (registro <= 10) {
                                            contMedia = contMedia + 1;
                                            if (registro >= 7) {
                                                System.out.println("Estadia Media - Paquete Semanal Incluido");
                                            } else {
                                                System.out.println("Estadia Media - Tarifa Estandar");
                                            }
                                        } else if (registro <= 20) {
                                            contLarga = contLarga + 1;
                                            if (i % 2 == 0) {
                                                System.out.println("Estadia Larga (Grupo Par - Descuento Temporada)");
                                            } else {
                                                System.out.println("Estadia Larga (Grupo Impar)");
                                            }
                                        } else {
                                            contExtendida = contExtendida + 1;
                                            if (registro % 7 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Estadia Extendida - HUESPED VIP SEMANAS COMPLETAS");
                                            } else {
                                                System.out.println("Estadia Extendida");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " noches");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " noches");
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
                        porcCorta = (contCorta * 100.0) / contValidos;
                        porcMedia = (contMedia * 100.0) / contValidos;
                        porcLarga = (contLarga * 100.0) / contValidos;
                        porcExtendida = (contExtendida * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcCorta = 0;
                        porcMedia = 0;
                        porcLarga = 0;
                        porcExtendida = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total de noches reservadas: " + sumaGeneral + " noches");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Huespedes VIP semanas completas: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " noches");
                    System.out.println("MAYOR RESERVACION: " + mayorGeneral + " noches");
                    System.out.println("Menor reservacion: " + menorGeneral + " noches");
                    System.out.println("Porcentajes -> Corta: " + porcCorta + "% | Media: " + porcMedia + "% | Larga: "
                            + porcLarga + "% | Extendida: " + porcExtendida + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " noches) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " noches)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total de noches reservadas: " + sumaGeneral + " noches");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Huespedes VIP semanas completas: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " noches");
                        System.out.println("MAYOR RESERVACION: " + mayorGeneral + " noches");
                        System.out.println("Menor reservacion: " + menorGeneral + " noches");
                        System.out.println("Porcentajes -> Corta: " + porcCorta + "% | Media: " + porcMedia
                                + "% | Larga: " + porcLarga + "% | Extendida: " + porcExtendida + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " noches) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " noches)");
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