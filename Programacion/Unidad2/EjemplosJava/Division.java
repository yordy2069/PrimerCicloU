import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dividendo, divisor, cont = 0;
        System.out.println("Ingrese el Dividendo");
        dividendo = sc.nextInt();
        System.out.println("Ingrese el Divisor");
        divisor = sc.nextInt();
        while (dividendo >= divisor && divisor > 0) {
            dividendo = dividendo - divisor;
            cont++;
        }
        if (cont > 0)
            System.out.println("El resultado es " + cont + " y el dividendo es:" + dividendo);
        else
            System.out.println("No es valor valido");

        sc.close();
    }
}
