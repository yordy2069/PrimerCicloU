import java.util.Scanner;

public class e2ControlProduccion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contMinima = 0, contEstandar = 0, contOptima = 0, contSobresaliente = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 2001;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 10001;
        double porcMinima = 0, porcEstandar = 0, porcOptima = 0, porcSobresaliente = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU CONTROL DE PRODUCCION INDUSTRIAL ===");
                    System.out.println("1. Procesar grupos y registros de produccion");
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
                    contMinima = 0;
                    contEstandar = 0;
                    contOptima = 0;
                    contSobresaliente = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 2001;
                    mayorGrupo = -1;
                    menorGrupo = 10001;
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos de operarios a procesar ");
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
                    // Ciclos anidados de grupos y 5 registros (ajustado a 5 segun instruccion)
                    for (i = 1; i <= grupos; i++) {
                        sumaParcial = 0;
                        System.out.println("Grupo #" + i);
                        for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                            registroValido = false;
                            while (!registroValido) {
                                try {
                                    System.out.println(
                                            "Ingrese las unidades producidas (10--2000) registro " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 10 && registro <= 2000) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 300) {
                                            contMinima = contMinima + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Produccion Minima (Grupo Piloto - Revisar maquinaria)");
                                            } else {
                                                System.out.println("Produccion Minima (Grupo Regular)");
                                            }
                                        } else if (registro <= 900) {
                                            contEstandar = contEstandar + 1;
                                            if (registro >= 600) {
                                                System.out.println("Produccion Estandar - Meta Cumplida");
                                            } else {
                                                System.out.println("Produccion Estandar - En Proceso");
                                            }
                                        } else if (registro <= 1500) {
                                            contOptima = contOptima + 1;
                                            if (i % 2 == 0) {
                                                System.out.println(
                                                        "Produccion Optima (Grupo Par - Turno Nocturno Bonificado)");
                                            } else {
                                                System.out.println("Produccion Optima (Grupo Impar - Turno Diurno)");
                                            }
                                        } else {
                                            contSobresaliente = contSobresaliente + 1;
                                            if (registro % 100 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println(
                                                        "Produccion Sobresaliente - LOTE ESPECIAL CERTIFICADO");
                                            } else {
                                                System.out.println("Produccion Sobresaliente");
                                            }
                                        }
                                        if (registro > mayorGeneral) {
                                            mayorGeneral = registro;
                                        }
                                        if (registro < menorGeneral) {
                                            menorGeneral = registro;
                                        }
                                    } else {
                                        System.out.println("Error: El valor debe estar entre 10 y 2000 ");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " unidades");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " unidades");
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
                        porcMinima = (contMinima * 100.0) / contValidos;
                        porcEstandar = (contEstandar * 100.0) / contValidos;
                        porcOptima = (contOptima * 100.0) / contValidos;
                        porcSobresaliente = (contSobresaliente * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcMinima = 0;
                        porcEstandar = 0;
                        porcOptima = 0;
                        porcSobresaliente = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total producido: " + sumaGeneral + " unidades");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Lotes especiales certificados: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " unidades");
                    System.out.println("MAYOR PRODUCCION: " + mayorGeneral + " unidades");
                    System.out.println("Menor produccion: " + menorGeneral + " unidades");
                    System.out.println("Porcentajes -> Minima: " + porcMinima + "% | Estandar: " + porcEstandar
                            + "% | Optima: " + porcOptima + "% | Sobresaliente: " + porcSobresaliente + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " u.) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " u.)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total producido: " + sumaGeneral + " unidades");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Lotes especiales certificados: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " unidades");
                        System.out.println("MAYOR PRODUCCION: " + mayorGeneral + " unidades");
                        System.out.println("Menor produccion: " + menorGeneral + " unidades");
                        System.out.println("Porcentajes -> Minima: " + porcMinima + "% | Estandar: " + porcEstandar
                                + "% | Optima: " + porcOptima + "% | Sobresaliente: " + porcSobresaliente + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " u.) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " u.)");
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