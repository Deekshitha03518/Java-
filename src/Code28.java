import java.util.ArrayList;
import java.util.Collections;

public class Code28 {
    public static void main(){

        //ArrayList = A resizeable array that stores object (autoboxing).
        //            Arrays are fixed in size, but ArrayLists can change.

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Coconut");

        fruits.remove(0);
        fruits.set(0,"Pineapple");

        System.out.println(fruits.get(0));
        System.out.println(fruits.size());

        Collections.sort(fruits);

        System.out.println(fruits);

        for(String fruit:fruits){
            System.out.println(fruit);
        }
    }
}