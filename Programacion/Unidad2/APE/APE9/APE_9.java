import java.util.Scanner;

public class APE_9 {

    public float num(String cadena){
        //float numero = 0.0f;
        String num = "";

        for(int j = 0; j < cadena.length(); j++){
            if(Character.isDigit(cadena.charAt(j)) || cadena.charAt(j) == '-'||cadena.charAt(j) == '.'){
                num = num+cadena.charAt(j);
            }
        }
        return Float.parseFloat(num);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String coordenada = "";
        float  x = 0.0f;
        float y = 0.0f;
        double angulo = 0.0f;
        float distancia = 0.0f;
        String aux = "";
        int respuesta = 1;
        APE_9 rp = new APE_9();
        
        do {
            System.out.println("ingrese la coordenada rectangular. Ejm: (9 ; -2)");
            coordenada = sc.next();
            for(int i = 0; i < coordenada.trim().length(); i++){
                if (coordenada.charAt(i) == ';') {
                    x = rp.num(aux);
                    aux = "";
                } else {
                    aux = aux + coordenada.charAt(i);
                }
            }
            y = rp.num(aux);
            distancia = (float) Math.sqrt((x * x) + (y * y));
            if (x > 0 && y > 0){
                angulo = Math.atan(x/y);
                angulo = Math.toDegrees(angulo);
                System.out.println("Coordenada Geografica: (" + distancia + "; N " + angulo + "º E)");
            } else if (x < 0 && y > 0){
                x = x * -1;
                angulo = Math.atan(x/y);
                angulo = Math.toDegrees(angulo);
                System.out.println("Coordenada Geografica: (" + distancia + "; N " + angulo + "º O)");
            } else if (x < 0 && y < 0){
                x = x*-1;
                y = y*-1;
                angulo = Math.atan(x/y);
                angulo = Math.toDegrees(angulo);
                System.out.println("Coordenada Geografica: (" + distancia + "; S " + angulo + "º O)");
            } else if (x > 0 && y < 0){
                y = y * -1;
                angulo = Math.atan(x/y);
                angulo = Math.toDegrees(angulo);
                System.out.println("Coordenada Geografica: (" + distancia + "; N " + angulo + "º E)");
            }   
            x = 0.0f;
            y = 0.0f;
            aux = "";
            System.out.println("¿desea convertir otra coordenada?: 1");
            System.out.println("salir: 2");
            respuesta = sc.nextInt();
        } while (respuesta != 2);
    sc.close();
}
}