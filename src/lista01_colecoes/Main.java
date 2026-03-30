package lista01_colecoes;

import java.util.*;
import java.util.ArrayList;
import java.util.Iterator;


public class Main{
    public static void main (String[] args){

        //Faça testes utilizando as implementações ArrayList, LinkedList
        //e Vector e compare o tempo total de cada uma.

        // #################### ArrayList ########################
        long startTimeArray  = System.nanoTime();
        ArrayList<Integer> ArraydeInteiros = new ArrayList<Integer>();
        for(int x = 0; x <= 100000; x++) {
            ArraydeInteiros.add(x);
        }

        //remover inteiros divisiveis por 3

        Iterator i = ArraydeInteiros.iterator();

        while (i.hasNext()){
            int item = (Integer) i.next();
            if (item %  3 == 0){
                i.remove();
            }
        }

        System.out.println("Valores restantes no array de " + ArraydeInteiros.size() + " elementos");
        long endTimeArray = System.nanoTime();
        System.out.println("Tempo decorrido (Arraylist): " + (endTimeArray - startTimeArray) + " nanosegundos");


        //############################# LinkedList###########################
        long startTimeLista = System.nanoTime();

        LinkedList<Integer> ListadeInteiros = new LinkedList<Integer>();
        for(int x = 0; x <= 100000; x++) {
            ListadeInteiros.add(x);
        }

        //remover inteiros divisiveis por 3
        Iterator L = ListadeInteiros.iterator();

        while (L.hasNext()){
            int item = (Integer) L.next();
            if (item %  3 == 0){
                L.remove();
            }
        }

        System.out.println("Valores restantes na lista de " + ListadeInteiros.size() + " elementos");
        long endTimeLista = System.nanoTime();
        System.out.println("Tempo decorrido (ListadeInteiros): " + (endTimeLista - startTimeLista) + " nanosegundos");

        //#################################### Vector ##########################################
        long startTimeVector = System.nanoTime();

        Vector<Integer> VectordeInteiros = new Vector<Integer>();
        for(int x = 0; x <= 100000; x++) {
            VectordeInteiros.add(x);
        }
        //remover inteiros divisiveis por 3
        Iterator V = VectordeInteiros.iterator();

        while (V.hasNext()) {
            int item = (Integer) V.next();
            if (item % 3 == 0) {
                V.remove();
            }
        }

        System.out.println("Valores restantes no vetor de " + ListadeInteiros.size() + " elementos");
        long endTimeVector = System.nanoTime();
        System.out.println("Tempo decorrido (ListadeInteiros): " + (endTimeVector - startTimeVector) + " nanosegundos");

    }
}
