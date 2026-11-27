package JennieID;

import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class InvertirNumeros {
    public static void main(String[]args){
        Stack<Integer> numeros = new Stack<>();

        for (int i = 1;i<=4;i++){
            numeros.push(i);
        }

        for (int j = 1;j<=4;j++){
            System.out.println(numeros.pop());
        }
    }
}

