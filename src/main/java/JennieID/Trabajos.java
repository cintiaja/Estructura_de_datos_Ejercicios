package JennieID;

import java.util.LinkedList;
import java.util.Queue;

public class Trabajos {
    public static void main(String[]args){

        Queue<Integer> trabajos = new LinkedList<>();

        trabajos.add(11);
        trabajos.add(12);
        trabajos.add(13);

        System.out.println(trabajos.poll());
        System.out.println(trabajos.poll());


        System.out.println(trabajos.peek());
    }
}
