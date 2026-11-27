package JennieID;

import java.util.Stack;

public class Paginas {
    public static void main(String[]args){
        Stack<String> paginas = new Stack<>();

        paginas.push("Inicio");
        paginas.push("Google");
        paginas.push("YouTube");

        paginas.pop();
        System.out.println(paginas.peek());

        paginas.pop();
        System.out.println(paginas.peek());
    }
}
