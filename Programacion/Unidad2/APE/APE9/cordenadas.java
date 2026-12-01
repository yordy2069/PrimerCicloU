import java.util.Scanner;

// Funciones
public class cordenadas {
    public float trasformarTex_Numero(String cadena) {
        char c;
        // Une directamente los caracteres
        StringBuilder num = new StringBuilder();
        // los indices empizan en 0
        for (int j = 0; j < cadena.length(); j++) {
            c = cadena.charAt(j);// Guarda solo una letra o num
            if ((c >= '0' && c <= '9') || c == '.' || (c == '-' && num.length() == 0)) {
                num.append(c);
            }
        }
        return Float.parseFloat(num.toString());
        // toString() convierte el StringBuilder a String para poder parsearlo a float
    }

    public float calcularDistancia(float x, float y) {
        return (float) Math.sqrt((x * x) + (y * y));// radio
    }

    public float calcularAngulo(float x, float y) {
        double angulo = Math.atan2(x, y);
        return (float) Math.toDegrees(angulo);
    }

    // Inicio del programa
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = " ", aux = "", repetir = "";
        float x = 0.0f, y = 0.0f, distancia = 0.0f, angulo = 0.0f;
        cordenadas rp = new cordenadas();
        do {
            cadena = " ";
            aux = "";
            repetir = "";
            x = 0.0f;
            y = 0.0f;
            distancia = 0.0f;
            angulo = 0.0f;

            System.out.println("Ingrese las coordenadas(x;y): ");
            cadena = sc.nextLine();

            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == ';') { // TODO
                    x = rp.trasformarTex_Numero(aux);
                    aux = "";
                } else {
                    aux = aux + cadena.charAt(i);
                }
            }

            y = rp.trasformarTex_Numero(aux);

            distancia = rp.calcularDistancia(x, y);

            /* angulo con arc /rumbo desde Y */
            if (x > 0 && y > 0) {
                System.out.println("Se encuentra al noreste");
                angulo = rp.calcularAngulo(x, y);
            } else if (x < 0 && y > 0) {
                x = x * -1;
                System.out.println("Se encuentra al noroeste");
                angulo = rp.calcularAngulo(x, y);
            } else if (x > 0 && y < 0) {
                y = y * -1;
                System.out.println("Se encuentra al sureste");
                angulo = rp.calcularAngulo(x, y);

            } else if (x < 0 && y < 0) {
                x = x * -1;
                y = y * -1;
                System.out.println("Se encuentra al suroeste");
                angulo = rp.calcularAngulo(x, y);
            } // finsi
            System.out.println("X: " + x + " y: " + y);
            System.out.printf("Cordenadas radio: %.2f y grados %.2f%n", distancia, angulo);
            // volver a reptir el proceso
            do {
                System.out.println("Que desea hacer: salir/continuar");
                repetir = sc.nextLine();
                if (!repetir.equalsIgnoreCase("salir") && !repetir.equalsIgnoreCase("continuar")) {
                    System.out.println("Error: Solo puede ingresar Salir o Continuar.");
                }
            } while (!repetir.equalsIgnoreCase("salir") && !repetir.equalsIgnoreCase("continuar"));
        } while (!repetir.equalsIgnoreCase("salir"));
        System.out.println("Programa finalizado.");
        sc.close();
    }
}