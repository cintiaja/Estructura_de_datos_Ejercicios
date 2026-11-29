package JennieID;

class Cola{
    int[] datos = new int[4];//el cupo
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
        if (tamano > 0) {
            int valor = datos[frente];
            frente = (frente + 1) % datos.length;
            tamano--;
            return valor;
        }
        return -1;
    }
}


public class Turnos {
    public static void main(String[]args){

        Cola cola = new Cola();

        cola.add(101);
        cola.add(102);
        cola.add(103);//el add es como el push de pila

        System.out.println(cola.poll());
        cola.add(104);

        System.out.println("///////////siguentes en la lista//////////");

        for(int i = 1; i <= 3; i++){
            System.out.println(cola.poll());//poll es como el pop
        }
    }
}
