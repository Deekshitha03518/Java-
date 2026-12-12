//Interface

interface Prey {

    void flee();

}
interface Predator {

    void hunt();
}


// Class

class Rabbit implements Prey{

    public void flee(){
        System.out.println("The rabbit is running away");
    }
}

class Hawk implements Predator{

    public void hunt(){
        System.out.println("The hawk is hunting");
    }
}

class Fish implements Prey,Predator{

    public void flee(){
        System.out.println("The fish is swimming away");
    }
    public void hunt(){
        System.out.println("The fish can't hunt");
    }
}


// Object

public class Code24 {
    public static void main(){

            // Interface = A blueprint for a class that specifies a set of abstract methods
            //             that implementing classes MUST define
            //              Supports multiple inheritance-like behaviour

        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Fish fish = new Fish();

        rabbit.flee();
        hawk.hunt();
        fish.flee();
        fish.hunt();

    }
}