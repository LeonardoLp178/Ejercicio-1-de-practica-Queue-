import java.util.Stack;

public class ArrayQueue<T> {
    private Object[] datos;
    private int frente;
    private int fin;
    private int tamano;
    private int capacidad;

    public ArrayQueue(int capacidad) {
        this.capacidad = capacidad;
        datos = new Object[capacidad];
        frente = 0;
        fin = -1;
        tamano = 0;
    }
    public void enqueue(T elemento) {
        if (tamano == capacidad) {
            throw new RuntimeException("La cola esta llena");
        }
        fin = (fin + 1) % capacidad;  
        datos[fin] = elemento;
        tamano++;
    }
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (estaVacia()) {
            throw new RuntimeException("La cola esta vacia");
        }
        T elemento = (T) datos[frente];
        frente = (frente + 1) % capacidad; 
        tamano--;
        return elemento;
    }
    public boolean estaVacia() {
        return tamano == 0;
    }
    public int size() {
        return tamano;
    }
    public void reverse() {
        Stack<T> pila = new Stack<>();
        while (!estaVacia()) {
            pila.push(dequeue());
        }
        while (!pila.isEmpty()) {
            enqueue(pila.pop());
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamano; i++) {
            int indice = (frente + i) % capacidad;
            sb.append(datos[indice]);
            if (i < tamano - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}