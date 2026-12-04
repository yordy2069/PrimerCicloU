import java.util.Scanner;

public class numeroperfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // sacar el numero perfecto y volver a repetir el proceso
        int numero;
        int suma;
        String repetir;
        do {
            tr
            System.out.println("Ingrese un numero para saber si es perfecto: ");
            numero = sc.nextInt();
            suma = 0;
            for (int i = 1; i < numero; i++) {
                if (numero % i == 0) {// si el numero es divisible por i, entonces es un divisor
                    suma += i;// sumar los divisores
                }
            }
            if (suma == numero) {
                System.out.println("El numero " + numero + " es perfecto.");
            } else {
                System.out.println("El numero " + numero + " no es perfecto.");
            }
            System.out.print("Desea volver a ejecutar? (salir / continuar): ");
            repetir = sc.next();
        } while (repetir.equalsIgnoreCase("continuar"));
        System.out.print("programa finalizado");
        sc.close();
    }
}
