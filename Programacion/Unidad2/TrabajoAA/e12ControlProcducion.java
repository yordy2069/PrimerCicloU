import java.util.Scanner;

public class e12ControlProcducion {
    public static void main(String[] args) {
        // activa el lector de teclado
        Scanner scanner = new Scanner(System.in);
        int operarios = 0, i, contRegistro, contValidos, contRechazados;
        double registro = 0, sumaParcial, sumaGeneral = 0, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;
        do {
            // Inicializamos los acumuladores y contadores generales en 0 cada vez que
            // inicia una ejecución
            sumaGeneral = 0;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = 9;
            menorGeneral = 2001;// cualquier dto les gane
            correcto = false;
            // Validamos la cantidad de clientes (Mientras + Intentar/Capturar)
            while (correcto == false) {
                try {
                    System.out.println("Ingrese la cantidad de operarios a procesar ");
                    operarios = scanner.nextInt();
                    if (operarios > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }
            // BLOQUE 2 (Los ciclos anidados de clientes y 2 registros)
            for (i = 1; i <= operarios; i++) {
                sumaParcial = 0;
                System.out.println("Operario #" + i);
                for (contRegistro = 1; contRegistro <= 2; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextDouble();
                            if (registro >= 10 && registro <= 2000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro; // GUARDAR el valor
                                System.out.println("--Clasificacion--");
                                if (registro < 500) {
                                    if (registro == 10) {
                                        System.out.println("Cantidad Minima");
                                    } else {
                                        System.out.println("Produccion Baja");
                                    }
                                } else if (registro <= 1500) {
                                    if (registro >= 1000) {
                                        System.out.println("Clasificación: Producción Media-Alta");
                                    } else {
                                        System.out.println("Clasificación: Producción Media-Baja");
                                    }
                                } else {
                                    if (registro == 2000) {
                                        System.out.println("Clasificación: Producción Máxima");
                                    } else {
                                        System.out.println("Clasificación: Producción Alta");
                                    }
                                }
                                // mayor valor
                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;// solo agrega los valores si cumplen
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 10 y 2000 ");
                                contRechazados = contRechazados + 1;
                            }
                        } catch (Exception e) {
                            System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                            scanner.next();
                            contRechazados = contRechazados + 1;
                        }

                    }
                }
                promParcial = sumaParcial / 2;
                System.out.println("Total parcial operario #" + i + " : " + sumaParcial);
                System.out.println("Promedio parcial operario #" + i + " : " + promParcial);
            }
            // Bloque 3
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado de unidades Faabricadas " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR produccion " + mayorGeneral);
            System.out.println("Menor produccion " + menorGeneral);
            if (promGeneral <= 500) {
                System.out.println("Produccion General baja");
            } else if (promGeneral <= 1000) {
                System.out.println("Prodcuccion General media");
            } else {
                System.out.println("Produccion General alta");
            }
            // Validar si desea repetir el procesamiento
            do {
                System.out.println("\n¿Desea realizar otro procesamiento completo? (S/N): ");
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