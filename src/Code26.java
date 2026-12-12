import java.util.Scanner;

abstract class Gadgets{
    abstract void get();
}
class TV extends Gadgets{
    void get(){
        System.out.println("You will get the remote");
    }
}
class Fan extends Gadgets {
    void get() {
        System.out.println("You will get the fan remote");
    }
}


public class Code26 {
    public static void main(){

        //Runtime polymorphism = When the method gets executed is decided at the runtime
        //                        based on the actual type of object

        Scanner scanner = new Scanner(System.in);
        Gadgets gadgets;

        System.out.print("Would you like to have TV or Fan? (1=TV,2=Fan):");
        int choice = scanner.nextInt();

        if(choice == 1){
            gadgets = new TV();
            gadgets.get();
        }
        else if(choice == 2){
            gadgets = new Fan();
            gadgets.get();
        }
    }
}