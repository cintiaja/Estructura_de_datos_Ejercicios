package JennieID;

import java.util.Stack;

public class InvertirLetas {
    public static void main(String[]args){
        Stack<Character> letras = new Stack<>();

        letras.push('J');
        letras.push('A');
        letras.push('V');
        letras.push('A');

        for(int i = 1;i<=4;i++){
            System.out.println(letras.pop());
        }
    }
}
