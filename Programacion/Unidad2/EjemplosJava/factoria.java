import java.util.Scanner;

public class  {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿En qué término quieres empezar? ");
        int inicio = scanner.nextInt();

        System.out.print("¿En qué término quieres terminar? ");
        int fin = scanner.nextInt();

        double sumaTotal = 0;

        // Variables para Fibonacci (1, 1, 2, 3, 5...)
        double fibAnterior = 0;
        double fibActual = 1;

        // Variable para ir generando los impares (1, 3, 5, 7...)
        int impar = 1;

        System.out.println("\n--- LISTA DE TÉRMINOS GENERADOS ---");

        // 'i' representa el número de término (Término 1, Término 2, etc.)
        for (int i = 1; i <= fin; i++) {
            
            // 1. Calculamos el factorial del número impar actual (ej. 3! = 1 * 2 * 3)
            double factorial = 1;
            for (int j = 1; j <= impar; j++) {
                factorial = factorial * j;
            }

            // 2. Calculamos el número de Fibonacci correspondiente
            double fiboDenominador;
            if (i == 1) {
                fiboDenominador = 1;
            } else {
                fiboDenominador = fibAnterior + fibActual;
                fibAnterior = fibActual;
                fibActual = fiboDenominador;
            }

            // 3. Mostramos y operamos solo si ya llegamos al término 'inicio'
            if (i >= inicio) {
                double division = factorial / fiboDenominador;
                String signoTexto;

                // Alternamos signos (+, -, +, -) empezando siempre en positivo en tu inicio
                if ((i - inicio) % 2 == 0) {
                    sumaTotal += division;
                    signoTexto = "+";
                } else {
                    sumaTotal -= division;
                    signoTexto = "-";
                }

                // Imprimimos el detalle en la lista
                System.out.printf("Término %d:  %s ( %d! / %.0f )  --->  %s %.4f\n", 
                                  i, signoTexto, impar, fiboDenominador, signoTexto, division);
            }

            // Preparamos el siguiente número impar para la próxima vuelta (1 -> 3 -> 5 -> 7...)
            impar += 2; 
        }

        System.out.println("-----------------------------------");
        System.out.printf("RESULTADO TOTAL DE LA SERIE: %.4f\n", sumaTotal);
        
        scanner.close();
    }
}
