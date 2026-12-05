package JennieID;

import java.util.Scanner;

class Nodo1{
    int dato;
    Nodo1 siguente;

    Nodo1 (int valor){
        this.dato = valor;
        this.siguente = null;
    }
}
class ListaEnlazada1 {
    Nodo1 inicio = null;

    public void agregar(int valor) {
        Nodo1 elemnento = new Nodo1(valor);

        if (inicio == null) {
            inicio = elemnento;
        } else {
            Nodo1 recorredor = inicio;

            while (recorredor.siguente != null) {
                recorredor = recorredor.siguente;
            }
            recorredor.siguente = elemnento;//te qeuivocaste aqui, te volviste a equivoicar, or que pusiste inicio
        }
    }

    public boolean buscar(int num) {
        Nodo1 recorredor = inicio;

        while (recorredor != null) {
            if (recorredor.dato == num) {//aqui te equivocaste recuerda que recorrer solo es ver, pero dato los tiene
                return true;
            } else {
                recorredor = recorredor.siguente;//recorredor no es un numero
            }
        }
        return false;//se te olvido, necesita algo que regresar por si acaso
    }
}

public class BuscarElemento {
    public static void main(String[] args) {
        ListaEnlazada1 lista = new ListaEnlazada1();

        lista.agregar(30);
        lista.agregar(20);
        lista.agregar(10);
        lista.agregar(40);

        Scanner numBuscar = new Scanner(System.in);

        System.out.println("Ingrese el numero que desea buscar:");
        int numero = numBuscar.nextInt();

        System.out.println(lista.buscar(numero));

    }
}

