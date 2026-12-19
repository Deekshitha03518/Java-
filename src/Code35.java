class Cow{
    void speak(){
        System.out.println(" Cow says *mooh* ");
    }
}


public class Code35 {
    public static void main(){

        //Anonymous class = A class that doesn't have a name. Cannot be reused.
        //                  Add custom behaviour without having to create a new class.
        //                  Often used for one time uses (TimerTask,Runnable,callbacks)

        Cow cow1 = new Cow();
        Cow cow2 = new Cow(){
            void speak(){                       //Anonymous class
                System.out.println(" Calf says *muhh* ");
            }
        };

        cow1.speak();
        cow2.speak();
    }
}