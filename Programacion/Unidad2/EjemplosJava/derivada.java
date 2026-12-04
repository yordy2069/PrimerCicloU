import java.util.Scanner;

public class derivada {

    // Convierte un texto numérico (incluyendo decimales y negativos) a float
    public float trasformarTex_Numero(String cadena) {
        char c;
        // Une directamente los caracteres
        StringBuilder num = new StringBuilder();
        // los indices empizan en 0
        // length contiente el tamaño de la cadena y cuenta hasta el final
        for (int j = 0; j < cadena.length(); j++) {
            c = cadena.charAt(j);// Guarda solo una letra o num
            if ((c >= '0' && c <= '9') || c == '.' || (c == '-' && num.length() == 0)) {
                /*
                 * num.length() == 0) es para que solo se pueda poner un signo negativo al
                 * inicio de la cadena
                 * // append() agrega el caracter al final de la cadena/ toavia es caracter
                 */
                num.append(c);
            }
        }

        // Si antes de la 'x' no había número (ej: "x^5" o "-x^5"), el coeficiente es 1
        // o -1
        if (num.length() == 0) {
            return 1.0f;
        } else if (num.toString().equals("-")) {
            // equals() compara el contenido de la cadena con el signo negativo
            return -1.0f;
        } // toString() convierte el StringBuilder a String para poder compararlo con "-"

        return Float.parseFloat(num.toString());
    }

    // Extrae el coeficiente recorriendo letra por letra hasta la 'x'
    public float obtenerCoeficiente(String termino) {
        String parteCoef = "";
        char c;

        for (int i = 0; i < termino.length(); i++) {
            c = termino.charAt(i);
            if (c == 'x' || c == 'X') {
                break; // Detiene el ciclo al encontrar la 'x'
            }
            if (c != ' ') {
                parteCoef = parteCoef + c;
            }
        }

        return trasformarTex_Numero(parteCoef);
    }

    // Extrae el exponente recorriendo letra por letra después de '^'
    public float obtenerExponente(String termino) {
        // definir variables
        String Expo = "";
        boolean exposi = false;
        boolean tieneX = false;
        char c;

        termino = termino.toLowerCase();
        for (int i = 0; i < termino.length(); i++) {
            c = termino.charAt(i);

            if (c == 'x') {
                tieneX = true; // revisa que exista x
            }
            if (exposi && c != ' ') {
                Expo = Expo + c; // Guarda el exponente si ya pasamos '^' y no es espacio
            }
            if (c == '^') {
                exposi = true; // se activa cuando encuentra el simbolo de exponente
            }
        }

        if (!tieneX) {
            return 0.0f; // si no tiene x es constante y valor 0
        }
        if (!exposi) {
            return 1.0f; // Tiene 'x' pero sin exponente visible
        }

        return trasformarTex_Numero(Expo);
    }

    // Guarda todo lo que está antes del operador
    public String extraerPrimerTermino(String cadena, char operador) {
        String primero = "";
        char c;

        for (int i = 0; i < cadena.length(); i++) {
            c = cadena.charAt(i);
            if (c == operador && i > 0) {
                break;
            }
            if (c != ' ') {
                primero = primero + c;
            }
        }
        return primero;
    }

    // Guarda todo lo que está después del operador
    public String extraerSegundoTermino(String cadena, char operador) {
        String segundo = "";
        boolean encontroOperador = false;
        char c;

        for (int i = 0; i < cadena.length(); i++) {
            c = cadena.charAt(i);

            if (encontroOperador == true && c != ' ') {
                segundo = segundo + c;
            }
            if (c == operador && i > 0 && encontroOperador == false) {
                encontroOperador = true;
            }
        }
        return segundo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        derivada rp = new derivada();
        int operacion = 0;
        String repetir = "", cadena = "", u = "", v = "", du = "", dv = "";
        float c = 0.0f, exp = 0.0f, coefU = 0.0f, expU = 0.0f, coefV = 0.0f, expV = 0.0f;

        do {
            System.out.println("DERIVADAS");
            System.out.println("Que funcion desea realizar:");
            System.out.println("Regla de la constante ----> 1");
            System.out.println("Regla de la potencia -----> 2");
            System.out.println("Constante por funcion-----> 3");
            System.out.println("Regla de la resta --------> 4");
            System.out.println("Regla de la suma ---------> 5");
            System.out.println("Regla del producto--------> 6");
            System.out.println("Regla del cociente -------> 7");
            System.out.print("Elija una opcion: ");
            operacion = sc.nextInt();
            sc.nextLine(); // Limpia el salto de línea que deja nextInt()

            switch (operacion) {
                case 1:
                    // Receta: La derivada de cualquier número solo siempre es $0$.
                    System.out.println(" Regla de la constante ");
                    System.out.print("Ingrese la constante Ejm: 8: ");
                    cadena = sc.nextLine();
                    if (cadena.contains("x") || cadena.contains("X")) {
                        System.out.println("Una constante no lleva 'x'.");
                    } else {
                        c = rp.trasformarTex_Numero(cadena);
                        System.out.println("f(x) = " + c + "  -->  f'(x) = 0");
                    }
                    break;

                case 2:
                    // Receta: Tomas el exponente, lo bajas a multiplicar adelante de la $x$, y al
                    // exponente original le restas $1$.
                    System.out.println(" Regla de la potencia ");
                    System.out.print("Ingrese la potencia Ejm: x^5: ");
                    cadena = sc.nextLine();

                    exp = rp.obtenerExponente(cadena);
                    if (exp == 0) {
                        System.out.println("f'(x) = 0");
                    } else {
                        System.out.println("f'(x) = " + exp + "x^" + (exp - 1));
                    }
                    break;

                case 3:
                    // Receta: Dejas el número quieto esperando adelante, derivas la parte de la $x$
                    // usando la regla anterior, y al final multiplicas ambos números.
                    System.out.println(" Regla de la constante por una funcion ");
                    System.out.print("Ingrese el termino Ejm: 5x^3: ");
                    cadena = sc.nextLine();

                    c = rp.obtenerCoeficiente(cadena);
                    exp = rp.obtenerExponente(cadena);

                    if (exp == 0) {
                        System.out.println("f'(x) = 0");
                    } else {
                        System.out.println("f'(x) = " + (c * exp) + "x^" + (exp - 1));
                    }
                    break;

                case 4:
                    // Se usa cuando tienes varios términos sumándose o restándose entre sí (como un
                    // polinomio largo).
                    System.out.println(" Regla de la resta ");
                    System.out.print("Ingrese dos terminos restando Ejm: 5x^3 - 2x^2: ");
                    cadena = sc.nextLine();
                    u = rp.extraerPrimerTermino(cadena, '-');
                    v = rp.extraerSegundoTermino(cadena, '-');

                    if (!u.isEmpty() && !v.isEmpty()) {
                        // Derivada de u
                        coefU = rp.obtenerCoeficiente(u);
                        expU = rp.obtenerExponente(u);
                        if (expU == 0) {
                            du = "0";
                        } else {
                            du = (coefU * expU) + "x^" + (expU - 1);
                        }

                        // Derivada de v
                        coefV = rp.obtenerCoeficiente(v);
                        expV = rp.obtenerExponente(v);
                        if (expV == 0) {
                            dv = "0";
                        } else {
                            dv = (coefV * expV) + "x^" + (expV - 1);
                        }

                        System.out.println("f'(x) = " + du + " - (" + dv + ")");
                    } else {
                        System.out.println("Formato incorrecto. Debe separar los terminos con '-'.");
                    }
                    break;

                case 5:
                    // Se usa cuando tienes varios términos sumándose o restándose entre sí (como un
                    // polinomio largo).
                    System.out.println(" Regla de la suma ");
                    System.out.print("Ingrese dos terminos sumando Ejm: 5x^3 + 2x^2: ");
                    cadena = sc.nextLine();
                    u = rp.extraerPrimerTermino(cadena, '+');
                    v = rp.extraerSegundoTermino(cadena, '+');

                    if (!u.isEmpty() && !v.isEmpty()) {
                        // Derivada de u
                        coefU = rp.obtenerCoeficiente(u);
                        expU = rp.obtenerExponente(u);
                        if (expU == 0) {
                            du = "0";
                        } else {
                            du = (coefU * expU) + "x^" + (expU - 1);
                        }

                        // Derivada de v
                        coefV = rp.obtenerCoeficiente(v);
                        expV = rp.obtenerExponente(v);
                        if (expV == 0) {
                            dv = "0";
                        } else {
                            dv = (coefV * expV) + "x^" + (expV - 1);
                        }

                        System.out.println("f'(x) = " + du + " + (" + dv + ")");
                    } else {
                        System.out.println("Formato incorrecto. Debe separar los terminos con '+'.");
                    }
                    break;

                case 6:
                    // Receta: Derivas la primera y la multiplicas por la segunda sin tocar, MÁS la
                    // primera sin tocar multiplicada por la derivada de la segunda.
                    System.out.println(" Regla del producto ");
                    System.out.print("Ingrese el producto con '*' Ejm: 2x^3 * 4x^2: ");
                    cadena = sc.nextLine();
                    u = rp.extraerPrimerTermino(cadena, '*');
                    v = rp.extraerSegundoTermino(cadena, '*');

                    if (!u.isEmpty() && !v.isEmpty()) {
                        // Derivada de u (u')
                        coefU = rp.obtenerCoeficiente(u);
                        expU = rp.obtenerExponente(u);
                        if (expU == 0) {
                            du = "0";
                        } else {
                            du = (coefU * expU) + "x^" + (expU - 1);
                        }

                        // Derivada de v (v')
                        coefV = rp.obtenerCoeficiente(v);
                        expV = rp.obtenerExponente(v);
                        if (expV == 0) {
                            dv = "0";
                        } else {
                            dv = (coefV * expV) + "x^" + (expV - 1);
                        }

                        System.out.println("Aplicando u'*v + u*v':");
                        System.out.println("f'(x) = (" + du + ") * (" + v + ") + (" + u + ") * (" + dv + ")");
                    } else {
                        System.out.println("Formato incorrecto. Debe separar los terminos con '*'.");
                    }
                    break;

                case 7:
                    // Receta: Es muy parecida a la del producto, pero lleva un signo MENOS en medio
                    // y todo se divide entre la parte de abajo elevada al cuadrado: (Derivada de
                    // arriba por abajo sin tocar, MENOS arriba sin tocar por derivada de abajo,
                    // todo dividido entre abajo al cuadrado).
                    System.out.println(" Regla del cociente ");
                    System.out.print("Ingrese el cociente con '/' Ejm: 6x^4 / 2x^2: ");
                    cadena = sc.nextLine();
                    u = rp.extraerPrimerTermino(cadena, '/');
                    v = rp.extraerSegundoTermino(cadena, '/');

                    if (!u.isEmpty() && !v.isEmpty()) {
                        coefV = rp.obtenerCoeficiente(v);
                        if (coefV == 0) {
                            System.out.println("Error matematico: No se puede dividir para 0.");
                        } else {
                            // Derivada de u (u')
                            coefU = rp.obtenerCoeficiente(u);
                            expU = rp.obtenerExponente(u);
                            if (expU == 0) {
                                du = "0";
                            } else {
                                du = (coefU * expU) + "x^" + (expU - 1);
                            }

                            // Derivada de v (v')
                            expV = rp.obtenerExponente(v);
                            if (expV == 0) {
                                dv = "0";
                            } else {
                                dv = (coefV * expV) + "x^" + (expV - 1);
                            }

                            System.out.println("Aplicando (u'*v - u*v') / v^2:");
                            System.out.println("f'(x) = [ (" + du + ") * (" + v + ") - (" + u + ") * (" + dv + ") ] / ("
                                    + v + ")^2");
                        }
                    } else {
                        System.out.println("Formato incorrecto. Debe separar los terminos con '/'.");
                    }
                    break;

                default:
                    System.out.println("Opcion no valida. Elija un numero del 1 al 7.");
                    break;
            }

            // Bucle de validación para continuar o salir
            do {
                System.out.print("\nDesea volver a ejecutar? (salir / continuar): ");
                repetir = sc.nextLine();
                if (!repetir.equalsIgnoreCase("salir") && !repetir.equalsIgnoreCase("continuar")) {
                    System.out.println("Error: Solo puede ingresar 'salir' o 'continuar'.");
                }
            } while (!repetir.equalsIgnoreCase("salir") && !repetir.equalsIgnoreCase("continuar"));

        } while (!repetir.equalsIgnoreCase("salir"));

        System.out.println("Programa finalizado.");
        sc.close();
    }
}