import java.util.Stack;

public class Ejercicio2 {
    public boolean esPlindromo(String texto) {
        if (texto == null) {
            return false;
        }
        String textoMin = texto.toLowerCase();
        Stack<Character> pila = new Stack<>();
        for (int i = 0; i < textoMin.length(); i++) {
            pila.add(textoMin.charAt(i));
        }
        String textoInvertido = "";
        while (!pila.isEmpty()) {
            textoInvertido = textoInvertido + pila.pop();
        }
        return textoMin.equals(textoInvertido);
    }  
    public static void main(String[] args) {
        Ejercicio2 ejercicio = new Ejercicio2();
        System.out.println(ejercicio.esPlindromo("Radar")); 
    }  
}