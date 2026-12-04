import java.util.Scanner;

public class e15ControlConsumoElectrico {
    public static void main(String[] args) {
        // Definicion de variables
        Scanner scanner = new Scanner(System.in);
        int medidores = 0, i, contRegistro, contValidos, contRechazados;
        float registro = 0.0f, sumaParcial, sumaGeneral = 0.0f, mayorGeneral, menorGeneral, promParcial, promGeneral;
        boolean correcto, registroValido;
        char repetir;

        // Proceso
        do {
            sumaGeneral = 0.0f;
            contValidos = 0;
            contRechazados = 0;
            mayorGeneral = -1.0f;
            menorGeneral = 1001.0f;
            correcto = false;

            while (correcto == false) {
                try {
                    System.out.println("=== MENU CONTROL DE CONSUMO ELECTRICO ===");
                    System.out.println("Ingrese la cantidad de medidores a procesar ");
                    medidores = scanner.nextInt();
                    if (medidores > 0) {
                        correcto = true;
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a 0.");
                    }
                } catch (Exception e) {
                    System.out.println("Dato Incorrecto solo valores numericos¡¡ ");
                    scanner.nextLine();
                }
            }

            for (i = 1; i <= medidores; i++) {
                sumaParcial = 0.0f;
                System.out.println("Medidor #" + i);
                for (contRegistro = 1; contRegistro <= 5; contRegistro++) {
                    registroValido = false;
                    while (!registroValido) {
                        try {
                            System.out.println("Ingrese el registro a procesar " + contRegistro);
                            registro = scanner.nextFloat();
                            if (registro >= 1 && registro <= 1000) {
                                registroValido = true;
                                contValidos = contValidos + 1;
                                sumaParcial = sumaParcial + registro;
                                sumaGeneral = sumaGeneral + registro;
                                System.out.println("--Clasificacion--");
                                if (registro <= 200) {
                                    if (i == 1) {
                                        System.out.println("Consumo Bajo - Medidor Principal");
                                    } else {
                                        System.out.println("Consumo Bajo - Medidor Regular");
                                    }
                                } else if (registro <= 600) {
                                    if (registro >= 400) {
                                        System.out.println("Consumo Moderado - Alerta Preventiva");
                                    } else {
                                        System.out.println("Consumo Moderado - Rango Normal");
                                    }
                                } else {
                                    if (registro % 100 == 0) {
                                        System.out.println("Consumo Alto - Sobrecarga Multiplo de 100");
                                    } else {
                                        System.out.println("Consumo Alto");
                                    }
                                }

                                if (registro > mayorGeneral) {
                                    mayorGeneral = registro;
                                }
                                if (registro < menorGeneral) {
                                    menorGeneral = registro;
                                }
                            } else {
                                System.out.println("Error: El valor debe estar entre 1 y 1000 ");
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
                System.out.println("Total parcial Medidor #" + i + " : " + sumaParcial + " kWh");
                System.out.println("Promedio parcial Medidor #" + i + " : " + promParcial + " kWh");
            }

            // Presentacion general
            promGeneral = sumaGeneral / contValidos;
            System.out.println("Total procesado en kilovatios hora " + sumaGeneral);
            System.out.println("Cantidad de registros validos " + contValidos);
            System.out.println("Cantidad de registros rechazados " + contRechazados);
            System.out.println("Promedio general " + promGeneral);
            System.out.println("MAYOR VALOR " + mayorGeneral);
            System.out.println("Menor valor " + menorGeneral);

            if (promGeneral <= 250) {
                System.out.println("Clasificacion final: Consumo energetico eficiente");
            } else if (promGeneral <= 650) {
                System.out.println("Clasificacion final: Consumo energetico moderado");
            } else {
                System.out.println("Clasificacion final: Consumo energetico elevado");
            }

            do {
                System.out.println("¿Desea realizar otro procesamiento completo? (S/N): ");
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