import java.util.InputMismatchException;
import java.util.Scanner;

public class Code29 {
    public static void main(){

        // Exception = An event that interrupts the normal flow of a program
        //             (Dividing by zero , file not founf , mismatch input type)
        //             try{} , catch{} , finally{}

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Enter the number: ");
            int number = scanner.nextInt();
            System.out.println(number);
        }
        //catch (Exception e) {
          //  throw new RuntimeException(e);
       // }
        catch(InputMismatchException e){
            System.out.println("This is not a number");
        }
        finally{
            scanner.close();
            System.out.println("This executes");
        }
    }
}