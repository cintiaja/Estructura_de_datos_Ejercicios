package JennieID;

class Nodo2 {
    int dato;
    Nodo2 siguente;

    Nodo2(int valor) {
        this.dato = valor;
        this.siguente = null;
    }
}

class ListaEnlazada2 {
    Nodo2 inicio = null;

    public void agregar(int valor) {
        Nodo2 elemnento = new Nodo2(valor);

        if (inicio == null) {
            inicio = elemnento;
        } else {
            Nodo2 recorredor = inicio;

            while (recorredor.siguente != null) {
                recorredor = recorredor.siguente;
            }
            recorredor.siguente = elemnento;
        }
    }

    public void mostrar() {
        Nodo2 recorredor = inicio;

        while (recorredor != null) {
            System.out.print(recorredor.dato);
            if (recorredor.siguente != null) {
            }
            recorredor = recorredor.siguente;
        }
        System.out.println();
    }

    public int mayor() {
        if (inicio == null) {
            return 0;
        }

        Nodo2 recorredor = inicio;
        int elMasGrande = recorredor.dato;

        while (recorredor != null) {
            if (recorredor.dato > elMasGrande) {
                elMasGrande = recorredor.dato;
            }
            recorredor = recorredor.siguente;
        }

        return elMasGrande;
    }
}

public class DatoMayor {
    public static void main(String[] args) {
        ListaEnlazada2 lista = new ListaEnlazada2();

        lista.agregar(25);
        lista.agregar(60);
        lista.agregar(15);
        lista.agregar(40);

        System.out.println("Lista:");
        lista.mostrar();

        System.out.println("El dato mayor es: " + lista.mayor());
    }
}