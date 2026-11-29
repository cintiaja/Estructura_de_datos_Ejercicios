package JennieID;

class Pila2{
    String[] palabras = new String[4];
    int tope = -1;

    public void push (String palabra){
        if(tope < palabras.length -1){
            tope++;
            palabras[tope] = palabra;
        }
    }
    public String pop() {
        String palabra = palabras[tope];
        tope--;
        return palabra;
    }

    public String peek() {
        return palabras[tope];
    }
}

public class Paginas {
    public static void main(String[]args){

        Pila2 pila = new Pila2();

        pila.push("Inicio");
        pila.push("Google");
        pila.push("YouTube");

        pila.pop();
        System.out.println(pila.peek());

        pila.pop();
        System.out.println(pila.peek());
    }
}
