import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Code37 {
    public static void main(){

        //JAVA Countdown timer program

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of seconds to countdown from: ");


        Timer timer = new Timer();
        TimerTask task = new TimerTask() {

            int count = scanner.nextInt();
            @Override
            public void run() {
                System.out.println(count);
                count--;
                if(count <= 0){
                    System.out.println("Happy new year!");
                    timer.cancel();
                }
            }
        };
        timer.scheduleAtFixedRate(task , 0,1000);
    }
}