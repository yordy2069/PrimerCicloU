import java.util.Scanner;

public class e4GestionBiblioteca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contSinPrestamos = 0, contBajo = 0, contModerado = 0, contAlto = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 31;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 151;
        double porcSinPrestamos = 0, porcBajo = 0, porcModerado = 0, porcAlto = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU CONTROL DE PRESTAMOS BIBLIOGRAFICOS ===");
                    System.out.println("1. Procesar grupos y prestamos de lectores");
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
                    contSinPrestamos = 0;
                    contBajo = 0;
                    contModerado = 0;
                    contAlto = 0;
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
                            System.out.println("Ingrese la cantidad de grupos de lectores a procesar ");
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
                                            "Ingrese la cantidad de libros prestados (0--30) registro " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 0 && registro <= 30) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro == 0) {
                                            contSinPrestamos = contSinPrestamos + 1;
                                            if (i == 1) {
                                                System.out.println(
                                                        "Sin prestamos (Grupo Nuevos Lectores - Requiere induccion)");
                                            } else {
                                                System.out.println("Sin prestamos (Grupo Regular)");
                                            }
                                        } else if (registro <= 10) {
                                            contBajo = contBajo + 1;
                                            if (registro >= 5) {
                                                System.out.println("Prestamo Bajo - Lectura Activa");
                                            } else {
                                                System.out.println("Prestamo Bajo - Lectura Inicial");
                                            }
                                        } else if (registro <= 20) {
                                            contModerado = contModerado + 1;
                                            if (i % 2 == 0) {
                                                System.out
                                                        .println("Prestamo Moderado (Grupo Par - Beneficio Extension)");
                                            } else {
                                                System.out.println("Prestamo Moderado (Grupo Impar)");
                                            }
                                        } else {
                                            contAlto = contAlto + 1;
                                            if (registro % 5 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Prestamo Alto - LECTOR DESTACADO CERTIFICADO");
                                            } else {
                                                System.out.println("Prestamo Alto");
                                            }
                                        }
                                        if (registro > mayorGeneral) {
                                            mayorGeneral = registro;
                                        }
                                        if (registro < menorGeneral) {
                                            menorGeneral = registro;
                                        }
                                    } else {
                                        System.out.println("Error: El valor debe estar entre 0 y 30 ");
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
                        System.out.println("Total parcial Grupo #" + i + " : " + sumaParcial + " libros");
                        System.out.println("Promedio parcial Grupo #" + i + " : " + promParcial + " libros");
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
                        porcSinPrestamos = (contSinPrestamos * 100.0) / contValidos;
                        porcBajo = (contBajo * 100.0) / contValidos;
                        porcModerado = (contModerado * 100.0) / contValidos;
                        porcAlto = (contAlto * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcSinPrestamos = 0;
                        porcBajo = 0;
                        porcModerado = 0;
                        porcAlto = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total de libros prestados: " + sumaGeneral + " libros");
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Lectores destacados certificados: " + contEspeciales);
                    System.out.println("Promedio general: " + promGeneral + " libros");
                    System.out.println("MAYOR PRESTAMO: " + mayorGeneral + " libros");
                    System.out.println("Menor prestamo: " + menorGeneral + " libros");
                    System.out.println("Porcentajes -> Sin prestamos: " + porcSinPrestamos + "% | Bajo: " + porcBajo
                            + "% | Moderado: " + porcModerado + "% | Alto: " + porcAlto + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                            + " libros) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " libros)");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total de libros prestados: " + sumaGeneral + " libros");
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Lectores destacados certificados: " + contEspeciales);
                        System.out.println("Promedio general: " + promGeneral + " libros");
                        System.out.println("MAYOR PRESTAMO: " + mayorGeneral + " libros");
                        System.out.println("Menor prestamo: " + menorGeneral + " libros");
                        System.out.println("Porcentajes -> Sin prestamos: " + porcSinPrestamos + "% | Bajo: " + porcBajo
                                + "% | Moderado: " + porcModerado + "% | Alto: " + porcAlto + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " (" + mayorGrupo
                                + " libros) | Menor: Grupo #" + grupoMenor + " (" + menorGrupo + " libros)");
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
