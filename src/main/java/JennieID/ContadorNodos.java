package JennieID;

class Nodo {
    int dato;//guarda el valor
    Nodo siguiente;//guarda la info del siguente vagon(referencia)

    Nodo(int valor) {//es un estructor se ejecuta cuando creamos un nodo nuevo
        this.dato = valor;//guarda el dato que recibimos dentro del nodo
        this.siguiente = null;//inicialmente no esta conectado
    }
}

class ListaEnlazada {
    Nodo inicio = null;

    public void agregar(int valor) {
        Nodo nuevo = new Nodo(valor);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo actual = inicio;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public int contar() {
        Nodo actual = inicio;
        int contador = 0;

        while (actual != null) {
            contador++;
            actual = actual.siguiente;
        }

        return contador;
    }

    public void mostrar() {
        Nodo actual = inicio;

        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

class ContadorNodo {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();

        lista.agregar(7);
        lista.agregar(14);
        lista.agregar(21);
        lista.agregar(28);
        lista.agregar(35);

        lista.mostrar();

        System.out.println("Total: " + lista.contar());
    }
}