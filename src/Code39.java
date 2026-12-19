import java.util.HashMap;

public class Code39 {
    public static void main(){

        //HashMap = A data structure that stores key-value pairs
        //          Keys are unique, but Values can be duplicated
        //          Does not maintain any order , but is memory efficient
        //          HashMap<Key> , <Value>

        HashMap<String , Double> map = new HashMap<>();

        map.put("Banana",25.87);
        map.put("Honey",140.95);
        map.put("Bread",250.76);
        map.put("Coconut",30.90);

       // map.put("Banana",123.07);  Hashmap cannot have duplicate value key
        //                           Even if it exists , it will override the element


        map.remove("Coconut");

        System.out.println(map.size());
        System.out.println(map);
        System.out.println(map.get("Banana"));
        System.out.println(map.containsKey("Coconut"));
        System.out.println(map.containsValue(250.76));

        if(map.containsKey("Honey")) {
            System.out.println(map.get("Honey"));
        }
        else{
            System.out.println("Key not found");
        }

        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }
    }
}