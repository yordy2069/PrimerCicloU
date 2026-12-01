public class tokenizar {
    public static void main(String[] args) {
        /*
         * fragmentar una cadena a mano
         * 1, 4, ana ,brigiy, guallas, 6
         */
        // Divide el texto usando la coma como delimitador
        String cadena = "1, 4, ana ,brigiy, guallas, 6";
        String aux = "";
        for (int i = 1; i <= cadena.length(); i++) {
            if (cadena.charAt(i) == ',') {
                System.out.println(aux.trim());
                aux = "";
            } else
                aux += cadena.charAt(i);
        }
        System.out.println("-" + cadena + "-");
    }
}
