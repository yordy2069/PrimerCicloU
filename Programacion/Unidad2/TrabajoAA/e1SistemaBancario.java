import java.util.Scanner;

public class e1SistemaBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contSinSaldo = 0, contBajo = 0, contMedio = 0, contAlto = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        float registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 10001;
        float promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 50001;
        float porcSinSaldo = 0, porcBajo = 0, porcMedio = 0, porcAlto = 0;
        boolean correcto, registroValido, datosProcesados;

        // Proceso
        do {
            datosProcesados = false;
            opcionMenu = 0;
            try {
                System.out.println("=== MENU SISTEMA BANCARIO ===");
                System.out.println("1. Procesar grupos y saldos de clientes");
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
                contSinSaldo = 0;
                contBajo = 0;
                contMedio = 0;
                contAlto = 0;
                contEspeciales = 0;
                mayorGeneral = -1;
                menorGeneral = 10001;
                mayorGrupo = -1;
                menorGrupo = 50001;
                grupoMayor = 0;
                grupoMenor = 0;
                correcto = false;

                while (correcto == false) {
                    try {
                        System.out.println("Ingrese la cantidad de grupos (clientes) a procesar ");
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

                for (i = 1; i <= grupos; i++) {
                    sumaParcial = 0;
                    System.out.println("Grupo / Cliente #" + i);
                    for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                        registroValido = false;
                        while (!registroValido) {
                            try {
                                System.out
                                        .println("Ingrese el saldo en dolares (0--10000) registro " + contRegistro);
                                registro = scanner.nextFloat();
                                if (registro >= 0 && registro <= 10000) {
                                    registroValido = true;
                                    contValidos = contValidos + 1;
                                    sumaParcial = sumaParcial + registro;
                                    sumaGeneral = sumaGeneral + registro;
                                    System.out.println("--Clasificacion--");
                                    if (registro == 0) {
                                        contSinSaldo = contSinSaldo + 1;
                                        if (i == 1) {
                                            System.out.println("Sin saldo (Grupo Inicial - Requiere apertura)");
                                        } else {
                                            System.out.println("Sin saldo (Grupo Regular)");
                                        }
                                    } else if (registro <= 1000) {
                                        contBajo = contBajo + 1;
                                        if (registro >= 500) {
                                            System.out.println("Promedio Bajo - Nivel Estandar");
                                        } else {
                                            System.out.println("Promedio Bajo - Nivel Minimo");
                                        }
                                    } else if (registro <= 5000) {
                                        contMedio = contMedio + 1;
                                        if (i % 2 == 0) {
                                            System.out.println("Promedio Medio (Grupo Par - Bonificable)");
                                        } else {
                                            System.out.println("Promedio Medio (Grupo Impar)");
                                        }
                                    } else {
                                        contAlto = contAlto + 1;
                                        if (registro % 1000 == 0) {
                                            contEspeciales = contEspeciales + 1;
                                            System.out.println("Promedio Alto - REGISTRO ESPECIAL VIP");
                                        } else {
                                            System.out.println("Promedio Alto");
                                        }
                                    }

                                    if (registro > mayorGeneral) {
                                        mayorGeneral = registro;
                                    }
                                    if (registro < menorGeneral) {
                                        menorGeneral = registro;
                                    }
                                } else {
                                    System.out.println("Error: El valor debe estar entre 0 y 10000 ");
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
                    System.out.println("Total parcial Grupo #" + i + " : $" + sumaParcial);
                    System.out.println("Promedio parcial Grupo #" + i + " : $" + promParcial);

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
                    porcSinSaldo = (contSinSaldo * 100.0f) / contValidos;
                    porcBajo = (contBajo * 100.0f) / contValidos;
                    porcMedio = (contMedio * 100.0f) / contValidos;
                    porcAlto = (contAlto * 100.0f) / contValidos;
                } else {
                    promGeneral = 0;
                    porcSinSaldo = 0;
                    porcBajo = 0;
                    porcMedio = 0;
                    porcAlto = 0;
                }
                datosProcesados = true;

                // Presentacion general
                System.out.println("--- INFORME GENERAL ---");
                System.out.println("Total procesado en dolares: $" + sumaGeneral);
                System.out.println("Cantidad de registros validos: " + contValidos);
                System.out.println("Cantidad de registros rechazados: " + contRechazados);
                System.out.println("Registros especiales VIP: " + contEspeciales);
                System.out.println("Promedio general: $" + promGeneral);
                System.out.println("MAYOR VALOR: $" + mayorGeneral);
                System.out.println("Menor valor: $" + menorGeneral);
                System.out.println("Porcentajes -> Sin saldo: " + porcSinSaldo + "% | Bajo: " + porcBajo
                        + "% | Medio: " + porcMedio + "% | Alto: " + porcAlto + "%");
                System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " ($" + mayorGrupo
                        + ") | Menor: Grupo #" + grupoMenor + " ($" + menorGrupo + ")");
            } else if (opcionMenu == 2) {
                if (datosProcesados == true) {
                    System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                    System.out.println("Total procesado en dolares: $" + sumaGeneral);
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Registros especiales VIP: " + contEspeciales);
                    System.out.println("Promedio general: $" + promGeneral);
                    System.out.println("MAYOR VALOR: $" + mayorGeneral);
                    System.out.println("Menor valor: $" + menorGeneral);
                    System.out.println("Porcentajes -> Sin saldo: " + porcSinSaldo + "% | Bajo: " + porcBajo
                            + "% | Medio: " + porcMedio + "% | Alto: " + porcAlto + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " ($" + mayorGrupo
                            + ") | Menor: Grupo #" + grupoMenor + " ($" + menorGrupo + ")");
                } else {
                    System.out.println("Aviso: Aun no se han procesado datos. Elija la opcion 1 primero.");
                }
            }
        } while (opcionMenu != 3);
        System.out.println("Programa finalizado.");
        scanner.close();
    }
}