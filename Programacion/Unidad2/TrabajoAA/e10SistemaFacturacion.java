import java.util.Scanner;

public class e10SistemaFacturacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Definicion de variables
        int grupos = 0, i, contRegistro, contValidos = 0, contRechazados = 0, opcionMenu;
        int contMinimo = 0, contEstandar = 0, contEmpresarial = 0, contCorporativo = 0, contEspeciales = 0;
        int grupoMayor = 0, grupoMenor = 0;
        double registro = 0, impuesto = 0, sumaImpuestos = 0, sumaParcial, sumaGeneral = 0;
        double mayorGeneral = -1, menorGeneral = 10001;
        double promParcial, promGeneral = 0, mayorGrupo = -1, menorGrupo = 50001;
        double porcMinimo = 0, porcEstandar = 0, porcEmpresarial = 0, porcCorporativo = 0;
        boolean correcto, registroValido, datosProcesados;
        char repetir;
        do {
            datosProcesados = false;
            opcionMenu = 0;
            // Proceso
            do {
                try {
                    System.out.println("=== MENU SISTEMA DE FACTURACION ===");
                    System.out.println("1. Procesar grupos e importes de facturas");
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
                    sumaImpuestos = 0;
                    contValidos = 0;
                    contRechazados = 0;
                    contMinimo = 0;
                    contEstandar = 0;
                    contEmpresarial = 0;
                    contCorporativo = 0;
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
                            System.out.println("Ingrese la cantidad de grupos de facturas a procesar ");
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
                                            .println("Ingrese el importe de la factura en dolares (1--10000) registro "
                                                    + contRegistro);
                                    registro = scanner.nextDouble();
                                    if (registro >= 1 && registro <= 10000) {
                                        registroValido = true;
                                        contValidos = contValidos + 1;
                                        impuesto = registro * 0.15;
                                        sumaImpuestos = sumaImpuestos + impuesto;
                                        sumaParcial = sumaParcial + registro;
                                        sumaGeneral = sumaGeneral + registro;
                                        System.out.println("--Clasificacion--");
                                        if (registro <= 500) {
                                            contMinimo = contMinimo + 1;
                                            if (i == 1) {
                                                System.out.println("Factura Minima (Grupo Consumidor Final - IVA: $"
                                                        + impuesto + ")");
                                            } else {
                                                System.out.println(
                                                        "Factura Minima (Grupo Regular - IVA: $" + impuesto + ")");
                                            }
                                        } else if (registro <= 2500) {
                                            contEstandar = contEstandar + 1;
                                            if (registro >= 1500) {
                                                System.out.println(
                                                        "Factura Estandar - Aplica Retencion (IVA: $" + impuesto + ")");
                                            } else {
                                                System.out.println(
                                                        "Factura Estandar - Sin Retencion (IVA: $" + impuesto + ")");
                                            }
                                        } else if (registro <= 6000) {
                                            contEmpresarial = contEmpresarial + 1;
                                            if (i % 2 == 0) {
                                                System.out.println(
                                                        "Factura Empresarial (Grupo Par - Credito Tributario - IVA: $"
                                                                + impuesto + ")");
                                            } else {
                                                System.out.println(
                                                        "Factura Empresarial (Grupo Impar - IVA: $" + impuesto + ")");
                                            }
                                        } else {
                                            contCorporativo = contCorporativo + 1;
                                            if (registro % 1000 == 0) {
                                                contEspeciales = contEspeciales + 1;
                                                System.out.println(
                                                        "Factura Corporativa - DECLARACION ESPECIAL AUDITADA (IVA: $"
                                                                + impuesto + ")");
                                            } else {
                                                System.out.println("Factura Corporativa (IVA: $" + impuesto + ")");
                                            }
                                        }
                                        if (registro > mayorGeneral) {
                                            mayorGeneral = registro;
                                        }
                                        if (registro < menorGeneral) {
                                            menorGeneral = registro;
                                        }
                                    } else {
                                        System.out.println("Error: El valor debe estar entre 1 y 10000 ");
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
                        porcMinimo = (contMinimo * 100.0) / contValidos;
                        porcEstandar = (contEstandar * 100.0) / contValidos;
                        porcEmpresarial = (contEmpresarial * 100.0) / contValidos;
                        porcCorporativo = (contCorporativo * 100.0) / contValidos;
                    } else {
                        promGeneral = 0;
                        porcMinimo = 0;
                        porcEstandar = 0;
                        porcEmpresarial = 0;
                        porcCorporativo = 0;
                    }
                    datosProcesados = true;
                    // Presentacion general
                    System.out.println("--- INFORME GENERAL ---");
                    System.out.println("Total facturado (sin impuestos): $" + sumaGeneral);
                    System.out.println("Total impuestos calculados (15%): $" + sumaImpuestos);
                    System.out.println("Total general con impuestos: $" + (sumaGeneral + sumaImpuestos));
                    System.out.println("Cantidad de registros validos: " + contValidos);
                    System.out.println("Cantidad de registros rechazados: " + contRechazados);
                    System.out.println("Facturas corporativas auditadas: " + contEspeciales);
                    System.out.println("Promedio general: $" + promGeneral);
                    System.out.println("MAYOR FACTURA: $" + mayorGeneral);
                    System.out.println("Menor factura: $" + menorGeneral);
                    System.out.println("Porcentajes -> Minima: " + porcMinimo + "% | Estandar: " + porcEstandar
                            + "% | Empresarial: " + porcEmpresarial + "% | Corporativa: " + porcCorporativo + "%");
                    System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " ($" + mayorGrupo
                            + ") | Menor: Grupo #" + grupoMenor + " ($" + menorGrupo + ")");
                } else if (opcionMenu == 2) {
                    if (datosProcesados == true) {
                        System.out.println("--- CONSULTA DE INFORME GENERAL ---");
                        System.out.println("Total facturado (sin impuestos): $" + sumaGeneral);
                        System.out.println("Total impuestos calculados (15%): $" + sumaImpuestos);
                        System.out.println("Total general con impuestos: $" + (sumaGeneral + sumaImpuestos));
                        System.out.println("Cantidad de registros validos: " + contValidos);
                        System.out.println("Cantidad de registros rechazados: " + contRechazados);
                        System.out.println("Facturas corporativas auditadas: " + contEspeciales);
                        System.out.println("Promedio general: $" + promGeneral);
                        System.out.println("MAYOR FACTURA: $" + mayorGeneral);
                        System.out.println("Menor factura: $" + menorGeneral);
                        System.out.println("Porcentajes -> Minima: " + porcMinimo + "% | Estandar: " + porcEstandar
                                + "% | Empresarial: " + porcEmpresarial + "% | Corporativa: " + porcCorporativo + "%");
                        System.out.println("Comparacion Grupos -> Mayor: Grupo #" + grupoMayor + " ($" + mayorGrupo
                                + ") | Menor: Grupo #" + grupoMenor + " ($" + menorGrupo + ")");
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