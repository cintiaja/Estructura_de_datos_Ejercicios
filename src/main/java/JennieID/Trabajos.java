package JennieID;

class Cola1{
    int[] datos = new int[5];
    int frente = 0;
    int fin = -1;
    int tamano = 0;


    public void add(int valor) {
        if (tamano < datos.length) {
            fin = (fin + 1) % datos.length;
            datos[fin] = valor;
            tamano++;
        }
    }

    public int poll() {
        if (tamano > 0) {//tamaño debe de ser mayor a cero, entonces eso hace que salte a return -1
            int valor = datos[frente];
            frente = (frente + 1) % datos.length;
            tamano--;
            return valor;
        }
        return -1;//esta por si acaso casi casi
    }

    public int peek() {//recuerda todo aquel que sea public int o alñgo asi que no sea void debe regresar algo
        if (tamano > 0) {//por eso el return
            return datos[frente];
        }
        return -1;
    }
}

public class Trabajos {
    public static void main(String[]args){

        Cola1 cola = new Cola1();

        cola.add(11);
        cola.add(12);
        cola.add(13);

        System.out.println(cola.poll());
        System.out.println(cola.poll());


        System.out.println(cola.peek());
    }
}
