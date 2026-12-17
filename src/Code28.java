import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Code28 {
    public static void main() {

        //ArrayList = A resizeable array that stores object (autoboxing).
        //            Arrays are fixed in size, but ArrayLists can change.

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the number of food you would like to have: ");
        int numOfFood = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= numOfFood; i++) {
            System.out.print("Enter the food " + i + ": ");
            String food = scanner.nextLine();
            foods.add(food);
        }
        System.out.println(foods);
        scanner.close();

    }
}