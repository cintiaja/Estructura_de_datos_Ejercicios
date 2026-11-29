package JennieID;


class Pila1{
    char[] letras = new char[5];
     int tope = -1;

    public void push(char letra) {//aqui no es una clase
        if (tope < letras.length - 1) {
            tope++;
            letras[tope] = letra;
        }
    }
        public char pop (){
            char letra = letras[tope];
            tope--;
            return letra;

        }


}
public class InvertirLetas {
    public static void main(String[]args){

        Pila1 pila = new Pila1();

        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        for(int i = 1;i<=4;i++){
            System.out.println(pila.pop());
        }
    }
}
