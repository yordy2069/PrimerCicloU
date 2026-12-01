import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {
        Float a, b, c = 0.0f;
        int option = 0, rep = 1;
        Scanner sc = new Scanner(System.in);
        // Menu
        while (rep == 1) {

            System.out.println("Bienvenido a la calculadora\nMenu");
            System.out.println("Opcion 1: Suma");
            System.out.println("Opcion 2: Resta");
            System.out.println("Opcion 3: Multiplicacion");
            System.out.println("Opcion 4: Division");
            option = sc.nextInt();
            System.out.println("Ingrese a");
            a = sc.nextFloat();
            System.out.println("Ingrese b");
            b = sc.nextFloat();
            switch (option) {
                case 1:
                    c = a + b;
                    System.out.println("La suma de " + a + " y " + b + " es " + c);

                    break;
                case 2:
                    c = a - b;
                    System.out.println("La resta de " + a + " y " + b + " es " + c);

                    break;
                case 3:
                    c = a * b;
                    System.out.println("La multiplicacion de " + a + " y " + b + " es " + c);

                    break;
                case 4:
                    c = a / b;
                    System.out.println("La division de " + a + " y " + b + " es " + c);
                default:
                    System.out.println("Error");
                    break;

            }
            System.out.println("Presione 1 si requiere realizar otra operacion");
            rep = sc.nextInt();
        }
        System.out.println("fin");
        sc.close();
    }
}
