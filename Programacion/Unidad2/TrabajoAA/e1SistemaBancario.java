import java.util.Scanner;

public class e1SistemaBancario {
    public static void main(String[] args) {
        // Activa el lector de teclado
        Scanner scanner = new Scanner(System.in);

        // 1. Declaración de variables respetando tu estilo
        int clientes = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contSinSaldo = 0, contBajo = 0, contMedio = 0, contAlto = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral = -1, menorGeneral = 10001;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 20001;
        double porcSinSaldo = 0, porcBajo = 0, porcMedio = 0, porcAlto = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        // 2. Ciclo Hacer-Mientras
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Ciclo Hacer-Mientras (do-while) del menú interactivo
            do {
                try {
                    System.out.println("---SISTEMA BANCARIO---");
                    System.out.println("Seleccione una opcion (1-3): ");
                    System.out.println("1. Procesar grupos y registros financieros");
                    System.out.println("2. Consultar nuevamente el informe general");
                    System.out.println("3. Finalizar sistema");
                    opcionMenu = scanner.nextInt();

                    if (opcionMenu < 1 || opcionMenu > 3) {
                        System.out.println("Error: Opcion fuera de rango (1-3).");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    opcionMenu = 0;
                    scanner.nextLine(); // Limpia el buffer del teclado
                }
                // Opción 1: Procesar datos
                if (opcionMenu == 1) {
                    // Inicializamos acumuladores y contadores en 0 cada vez que inicia un
                    // procesamiento
                    sumaGeneral = 0;
                    contValidos = 0;
                    contRechazados = 0;
                    contSinSaldo = 0;
                    contBajo = 0;
                    contMedio = 0;
                    contAlto = 0;
                    contEspeciales = 0;
                    mayorGeneral = -1;
                    menorGeneral = 10001; // Cualquier dato válido le gana
                    mayorGrupo = -1;
                    menorGrupo = 20001; // Cualquier suma de 2 registros válidos le gana
                    grupoMayor = 0;
                    grupoMenor = 0;
                    correcto = false;
                    // Validamos la cantidad de grupos/clientes (Mientras + Try/Catch)
                    while (correcto == false) {
                        try {
                            System.out.println("Ingrese la cantidad de grupos (clientes) a procesar ");
                            clientes = scanner.nextInt();
                            if (clientes > 0) {
                                correcto = true;
                            } else {
                                System.out.println("Error: La cantidad debe ser mayor a 0.");
                            }
                        } catch (Exception e) {
                            System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                            scanner.nextLine();
                        }
                    }
                    // BLOQUE 2: Ciclos anidados de grupos (clientes) y 2 registros
                    for (i = 1; i <= clientes; i++) {
                        sumaParcial = 0;
                        System.out.println("Grupo / Cliente #" + i);
                        for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                            registroValido = false;
                            while (!registroValido) {
                                try {
                                    System.out.println("Ingrese el registro a procesar " + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 0 && registro <= 10000) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro; // GUARDAR el valor
                                        System.out.println("--Clasificacion--");
                                        // Condicionales múltiples y anidadas (evalúan saldo y grupo)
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
                                            // Operador módulo (%) verifica si el grupo 'i' es par
                                            if (i % 2 == 0) {
                                                System.out.println("Promedio Medio (Grupo Par - Bonificable)");
                                            } else {
                                                System.out.println("Promedio Medio (Grupo Impar)");
                                            }
                                        } else {
                                            contAlto = contAlto + 1;
                                            // Condición especial: saldo alto y múltiplo exacto de 1000
                                            if (registro % 1000 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println("Promedio Alto - REGISTRO ESPECIAL VIP");
                                            } else {
                                                System.out.println("Promedio Alto");
                                            }
                                        }
                                        // Detección de valores extremos generales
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
                        // Informe parciaL de cada grupo
                        promParcial = sumaParcial / 5;
                        System.out.println("Total parcial Grupo #" + i + " : $" + sumaParcial);
                        System.out.println("Promedio parcial Grupo #" + i + " : $" + promParcial);
                        // Comparación de resultados entre grupos
                        if (sumaParcial > mayorGrupo) {
                            mayorGrupo = sumaParcial;
                            grupoMayor = i;
                        }
                        if (sumaParcial < menorGrupo) {
                            menorGrupo = sumaParcial;
                            grupoMenor = i;
                        }
                    }
                    // Bloque 3: Cálculos generales evitando división entre cero
                    if (contValidos > 0) {
                        promGeneral = sumaGeneral / contValidos;
                        porcSinSaldo = (contSinSaldo * 100.0) / contValidos;
                        porcBajo = (contBajo * 100.0) / contValidos;
                        porcMedio = (contMedio * 100.0) / contValidos;
                        porcAlto = (contAlto * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcSinSaldo = 0;
                        porcBajo = 0;
                        porcMedio = 0;
                        porcAlto = 0;
                    }
                    datosProcesados = true;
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
                    // Opción 2: Consultar nuevamente los resultados almacenados
                    if (datosProcesados == true) {
                        System.out.println("\n--- CONSULTA DE INFORME GENERAL ---");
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
            // Validar si desea reiniciar todo el sistema
            do {
                System.out.println("\n¿Desea reiniciar todo el sistema desde cero? (S/N): ");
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