package stackHandler.handler;


import umg.edu.gt.data_structure.stack.CustomStack; // Importamos tu librería

public class SymbolValidator {
    
    public boolean validate(String expression) {
        // Usamos TU pila, no la de Java
        CustomStack<Character> stack = new CustomStack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            // Si es apertura, va a la pila
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } 
            // Si es cierre, validamos
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false; // Error: Hay un cierre pero la pila está vacía
                }
                
                char topChar = stack.pop();
                if (!isMatchingPair(topChar, ch)) {
                    return false; // Error: Los símbolos no hacen pareja
                }
            }
        }
        // Si al terminar de leer todo, la pila está vacía, la expresión es correcta
        return stack.isEmpty(); 
    }

    // Método auxiliar para saber si hacen pareja
    private boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
}