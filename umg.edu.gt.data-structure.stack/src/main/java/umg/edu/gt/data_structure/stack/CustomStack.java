package umg.edu.gt.data_structure.stack;

public class CustomStack<T> {
    private Node<T> top; // La cabeza de la pila
    private int size;    // Variable para rastrear la cantidad de elementos

    public CustomStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.setNext(top);
        top = newNode;
        size++; // Aumentamos el contador
    }

    public T pop() {
        if (isEmpty()) return null;
        T data = top.getData();
        top = top.getNext();
        size--; // Disminuimos el contador
        return data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    // 1. Implementación de getSize()
    public int getSize() {
        return this.size;
    }

    // 2. Implementación de getNodeInit() (El fondo de la pila)
    /*
     * Explicación del profesor:
     * El nodo inicial es el PRIMERO que insertaste. Como la pila crece hacia arriba,
     * el primer nodo queda hasta abajo, apuntando a 'null'.
     * Para encontrarlo, debemos empezar en la cabeza (top) y "saltar" de nodo en nodo
     * usando getNext() hasta encontrar el nodo cuyo 'next' sea null.
     */
    public Node<T> getNodeInit() {
        if (isEmpty()) {
            return null; // Si la pila está vacía, no hay nodo inicial
        }
        
        Node<T> current = top; // Empezamos en la cabeza
        
        // Mientras el nodo actual tenga otro nodo debajo de él...
        while (current.getNext() != null) {
            current = current.getNext(); // ...saltamos al siguiente
        }
        
        // Cuando el ciclo termina, 'current' es el nodo del fondo
        return current; 
    }
}