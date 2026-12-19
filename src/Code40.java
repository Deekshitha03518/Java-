import java.util.Scanner;

public class Code40 {
    public static void main(){


        //Enums = (Enumerations) A special kind of class that represents a fixed set of constraints
        //         They improve code readability and are easy to maintain
        //         More efficient with switches when comparing Strings

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the day of the week: ");
        String response = scanner.nextLine().toUpperCase();


        //Day day = Day.SUNDAY;
        //System.out.println(day);
        //System.out.println(day.getDayNumber());

        try {
            Day day = Day.valueOf(response);

            switch (day) {
                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("IT IS A WEEKDAY");
                case SATURDAY,
                     SUNDAY -> System.out.println("IT IS A WEEKEND");
            }
        }
        catch(IllegalArgumentException e){
            System.out.println("Please enter a valid day");
        }
    }
}