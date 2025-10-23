import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

/**
 * Doing linear searches to find a requested number.
 *
 * @author Beni Nkongolo
 * @version 1.0
 * @since 2025-10-20
 */
public final class LinearSearchProgram {
    private LinearSearchProgram() { } // hide constructor
    /**
     * Makes 10 random numbers, and lists them to the user.
     * The user then asks for a number and it finds it in the array.
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Create an array of 10 random numbers between 0 and 100
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(101); // generates numbers 0–100
        }

        // Sort the array
        Arrays.sort(numbers);

        // Loop until the user decides to quit
        boolean loop = true;
        while (loop) {
            // Display the sorted list
            System.out.print("What number are you searching for "
            + "in the list below? Enter \"q\" to quit.\n");
            for (int num : numbers) {
                System.out.print(num + " ");
            }
            System.out.print("\nNumber: ");

            String input = scanner.nextLine().trim();

            // Check if user wants to quit
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Thank you for playing!");
                loop = false; // end the loop
                break;
            }

            try {
                int target = Integer.parseInt(
                    input); // convert input to a number
                int index = linearSearch(numbers, target);

                // Output results
                if (index != -1) {
                    System.out.println(
                            "The number " + target
                            + " is found at index " + index + ".\n");
                } else {
                    System.out.println(
                            "The number " + target
                            + " is not found in the list of numbers.\n");
                }

            } catch (NumberFormatException e) {
                // Handle invalid input safely
                System.out.println(
                    "Please enter a valid number or 'q' to quit.\n");
            }
        }

        scanner.close(); // Close scanner to free resources
    }

    /**
     * Performs a linear search on the array.
     * @param arr The array to search through
     * @param target The number to find
     * @return The index of the target number if found, -1 otherwise
     */
    public static int linearSearch(final int[] arr, final int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Return the index if found
            }
        }
        return -1; // Return -1 if not found
    }
}
