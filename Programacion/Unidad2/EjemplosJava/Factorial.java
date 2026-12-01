import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int factorial, res = 0;
        System.out.println("Ingrese el factorial");
        factorial = sc.nextInt();
        // System.out.println("Ingrese la hasta que numero desea la multiplica....");
        // n= sc.nextInt();
        for (int i = 1; factorial <= i; i++)

            res = i * factorial;
        System.out.println(" respuesta " + res);
    }
}
