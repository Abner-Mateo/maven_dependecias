package stackHandler.handler; // ¡No borres esta línea, deja la tuya!

// 1. Aquí agregamos los imports de la librería que tú creaste
import umg.edu.gt.data_structure.stack.CustomStack;
import umg.edu.gt.data_structure.stack.Node;

public class Main {
    public static void main(String[] args) {
        
        // --- PRUEBA A: El Validador ---
        SymbolValidator validator = new SymbolValidator();
        String expresionValida = "{[a + b] * (c - d)}";
        String expresionInvalida = "{[a + b] * (c - d}";
        
        System.out.println("--- PRUEBA DEL VALIDADOR ---");
        System.out.println("Expresión 1: " + expresionValida + " -> ¿Es válida? " + validator.validate(expresionValida));
        System.out.println("Expresión 2: " + expresionInvalida + " -> ¿Es válida? " + validator.validate(expresionInvalida));


        // --- PRUEBA B: Métodos getSize y getNodeInit ---
        System.out.println("\n--- PRUEBA DE MÉTODOS DE LA PILA ---");
        CustomStack<String> miPila = new CustomStack<>();
        
        miPila.push("Primer elemento (El Fondo)"); // Este será el NodeInit
        miPila.push("Segundo elemento");
        miPila.push("Tercer elemento (La Cabeza)"); // Este es el Top
        
        System.out.println("Cantidad de elementos (getSize): " + miPila.getSize());
        
        Node<String> nodoInicial = miPila.getNodeInit();
        if (nodoInicial != null) {
            System.out.println("El dato del nodo inicial es: " + nodoInicial.getData());
        }
    }
}