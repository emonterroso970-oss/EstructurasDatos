package estructurasdatos;

public class Pila {

    private Nodo cima;

    public Pila() {
        cima = null;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        System.out.println("Elemento agregado a la pila: " + dato);
    }

    public void pop() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.println("Elemento eliminado: " + cima.dato);
            cima = cima.siguiente;
        }
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
        } else {
            Nodo aux = cima;
            System.out.println("Elementos de la pila:");
            while (aux != null) {
                System.out.println(aux.dato);
                aux = aux.siguiente;
            }
        }
    }
}