package estructurasdatos;

import java.util.Scanner;

public class EstructurasDatos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();
        Cola cola = new Cola();
        ArbolBinario arbol = new ArbolBinario();

        int opcion;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Operaciones con Pila");
            System.out.println("2. Operaciones con Cola");
            System.out.println("3. Crear Arbol Binario");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    int opPila;
                    do {
                        System.out.println("\n--- PILA ---");
                        System.out.println("1. Push");
                        System.out.println("2. Pop");
                        System.out.println("3. Mostrar");
                        System.out.println("4. Volver");
                        opPila = sc.nextInt();

                        switch (opPila) {
                            case 1:
                                System.out.print("Ingrese numero: ");
                                pila.push(sc.nextInt());
                                break;
                            case 2:
                                pila.pop();
                                break;
                            case 3:
                                pila.mostrar();
                                break;
                        }
                    } while (opPila != 4);
                    break;

                case 2:
                    int opCola;
                    do {
                        System.out.println("\n--- COLA ---");
                        System.out.println("1. Enqueue");
                        System.out.println("2. Dequeue");
                        System.out.println("3. Mostrar");
                        System.out.println("4. Volver");
                        opCola = sc.nextInt();

                        switch (opCola) {
                            case 1:
                                System.out.print("Ingrese numero: ");
                                cola.enqueue(sc.nextInt());
                                break;
                            case 2:
                                cola.dequeue();
                                break;
                            case 3:
                                cola.mostrar();
                                break;
                        }
                    } while (opCola != 4);
                    break;

                case 3:
                    arbol.crearArbol();
                    arbol.mostrar();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }
}
