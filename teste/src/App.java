import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0, largest, smallest;

        // Input of 10 numbers, using a for loop that updates itself at each iteration. The trycatch method could be used to handle invalid inputs, but since is a simple example, it was not implemented.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter the number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }

        // Displaying the 10 numbers entered by the user
        System.out.print("Entered numbers: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Using double to calculate the average, thus avoiding precision problems
        double average = (double) sum / numbers.length;
        System.out.printf("Average: %.2f%n", average);

        // Finding the largest and smallest number entered, where the variables largest and smallest are initialized with the first number in the array and are updated as the loop goes through the numbers
        largest = smallest = numbers[0];
        for (int num : numbers) {
            if (num > largest) largest = num;
            if (num < smallest) smallest = num;
        }
        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);

        sc.close();
    }
}