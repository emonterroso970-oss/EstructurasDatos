package estructurasdatos;

public class Nodo {

    int dato;
    Nodo siguiente;      // Para pila y cola (lista enlazada)
    Nodo izquierdo;      // Para árbol binario
    Nodo derecho;        // Para árbol binario

    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
        this.izquierdo = null;
        this.derecho = null;
    }
}

