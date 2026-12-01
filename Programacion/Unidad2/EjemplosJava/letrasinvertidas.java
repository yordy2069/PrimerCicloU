import java.util.Scanner;

public class letrasinvertidas {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "", res = "";
        System.out.println("Ingrese una palabra");
        palabra = sc.next();
        System.out.println(palabra.trim().length());
        StringBuilder invertida = new StringBuilder(palabra);
        invertida.reverse();
        System.out.println("La palabra invertida es: " + invertida.toString());
        sc.close();
}
