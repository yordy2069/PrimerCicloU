import java.util.Scanner;

public class Finobachi {
    public static void main(String[] args) {
        int inicio = 0, fin = 0;
        double sumaTotal = 0;
        double fibAnterior = 0;
        double fibActual = 1;
        // generar los impares
        int impar = 1;
        double factorial;
        double fiboDenominador;
        double division;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Termino a empezar ");
        inicio = scanner.nextInt();
        System.out.println("En qué término desea terminar ");
        fin = scanner.nextInt();

        System.out.println("Lista de numeros");
        for (int i = 1; i <= fin; i++) {
            factorial = 1;
            for (int j = 1; j <= impar; j++) {
                factorial = factorial * j;
            }
            // numero finobachi
            if (i == 1) {
                fiboDenominador = 1;
            } else {
                fiboDenominador = fibAnterior + fibActual;
                fibAnterior = fibActual;
                fibActual = fiboDenominador;
            }
            // Mostramos hasta inicio
            if (i >= inicio) {
                division = factorial / fiboDenominador;
                String signoTexto;
                // alternamos signos + inicio
                if ((i - inicio) % 2 == 0) {
                    sumaTotal += division;
                    signoTexto = "+";
                } else {
                    sumaTotal -= division;
                    signoTexto = "-";
                }
                // Imprimimos el detalle en la lista
                System.out.printf("Término %d:  %s ( %d! / %.0f )  --->  %s %.4f\n", i, signoTexto, impar,
                        fiboDenominador, signoTexto, division);
            }
            impar += 2;
        }
        System.out.println("-----------------------------------");
        System.out.printf("RESULTADO TOTAL DE LA SERIE: %.4f\n", sumaTotal);
        scanner.close();
    }
}