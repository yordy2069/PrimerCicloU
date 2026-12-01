import java.util.Scanner;

public class promedad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option = 1, cont = 0, edad = 0;
        float prom = 0.0f;
        while (option == 1) {
            System.out.println("Ingrese la edad");
            edad = edad + sc.nextInt();
            cont++;
            System.out.println("Presione 1 si requiere agregar");
            option = sc.nextInt();
        }
        prom = (float) edad / (float) cont;
        System.out.println("El promedio de edad es --->" + prom);
        sc.close();
    }
}
