import java.util.Stack;

public class Ejercicio1 {

    public String invertString(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }

        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < texto.length(); i++) {
            pila.add(texto.charAt(i));
        }

        StringBuilder textoInvertido = new StringBuilder();
        while (!pila.isEmpty()) {
            textoInvertido.append(pila.pop());
        }

        return textoInvertido.toString();
    }

    public static void main(String[] args) {
        Ejercicio1 ejercicio = new Ejercicio1();
        System.out.println(ejercicio.invertString("COMPUTACION"));
    }
}