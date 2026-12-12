interface Vehicle{
    void go();
}

class Truck implements Vehicle{
    public void go(){
        System.out.println("You drive the truck");
    }
}
class Bike implements Vehicle{
    public void go(){
        System.out.println("You ride the bike");
    }
}
class Boat implements Vehicle{
    public void go(){
        System.out.println("You sail the boat");
    }
}



public class Code25 {
    public static void main(){

        //Polymorphism = Many forms
        //                Objects can identify another objects
        //                Objects can be treated as objects of a common superclass

        Truck truck = new Truck();
        Bike bike = new Bike();
        Boat boat = new Boat();

        Vehicle[] vehicles = {truck , bike , boat};

        for(Vehicle vehicle : vehicles){
            vehicle.go();
        }
    }
}