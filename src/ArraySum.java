
public class ArraySum {
    public static void main(String[] args) {

        int arr[] = new int[5];
        int sum = 0;

        try {
            for (int i = 0; i < 5; i++) {
                arr[i] = Integer.parseInt(args[i]);
                sum = sum + arr[i];
            }

            double average = sum / 5.0;

            System.out.println("Sum = " + sum);
            System.out.println("Average = " + average);
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught:Array index is out of bounds!");
        }
    }
}