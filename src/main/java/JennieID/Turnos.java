package JennieID;

import java.util.LinkedList;
import java.util.Queue;

public class Turnos {
    public static void main(String[]args){
        Queue<Integer> turnos = new LinkedList<>();

        turnos.add(101);
        turnos.add(102);
        turnos.add(103);

        System.out.println(turnos.poll());
        turnos.add(104);

        System.out.println("///////////siguentes en la lista//////////");

        for(int i = 1; i <= 3; i++){
            System.out.println(turnos.poll());
        }
    }
}
