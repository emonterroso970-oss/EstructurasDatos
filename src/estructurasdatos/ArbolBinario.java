package estructurasdatos;

import java.util.Scanner;

public class ArbolBinario {

    private Nodo raiz;
    private Scanner sc = new Scanner(System.in);

    public void crearArbol() {
        System.out.print("Ingrese el valor de la raíz: ");
        int dato = sc.nextInt();
        raiz = new Nodo(dato);
        agregarHijos(raiz);
    }

    private void agregarHijos(Nodo nodo) {
        System.out.print("¿Desea agregar hijo izquierdo a " + nodo.dato + "? (1=Si / 0=No): ");
        int opcionIzq = sc.nextInt();

        if (opcionIzq == 1) {
            System.out.print("Ingrese el valor del hijo izquierdo: ");
            int datoIzq = sc.nextInt();
            nodo.izquierdo = new Nodo(datoIzq);
            agregarHijos(nodo.izquierdo);
        }

        System.out.print("¿Desea agregar hijo derecho a " + nodo.dato + "? (1=Si / 0=No): ");
        int opcionDer = sc.nextInt();

        if (opcionDer == 1) {
            System.out.print("Ingrese el valor del hijo derecho: ");
            int datoDer = sc.nextInt();
            nodo.derecho = new Nodo(datoDer);
            agregarHijos(nodo.derecho);
        }
    }

    public void mostrarPreOrden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            mostrarPreOrden(nodo.izquierdo);
            mostrarPreOrden(nodo.derecho);
        }
    }

    public void mostrar() {
        System.out.println("Recorrido PreOrden del árbol:");
        mostrarPreOrden(raiz);
        System.out.println();
    }
}
