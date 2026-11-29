package JennieID;

import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

class Pila{
    int [] numeros = new int[5];
    int tope = -1;

    public void push (int numero){
        tope++;
        numeros[tope] = numero;
    }

    public int pop(){
        int numero = numeros[tope];
        tope--;
        return numero;
    }

}
public class InvertirNumeros {
    public static void main(String[]args){

        Pila pila = new Pila();

        for (int i = 1;i<=4;i++){
            pila.push(i);
        }

        for (int j = 1;j<=4;j++){
            System.out.println(pila.pop());
        }
    }
}

