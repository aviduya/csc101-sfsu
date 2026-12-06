import java.util.Scanner;

public class Problems {

    public void run1() {
        /*
        Write a Java program that sums of all the even numbers between 0 and 150. Please print the sum to the console after the loop
        */
        int total = 0;
        for (int i = 0; i <= 150; i++) {
            if (i % 2 == 0) {
                total += i;
            }
        }
        IO.print(total);
    }

    public void run2() {
        for (int i = 0; i <= 6; i++) {
            for (int j = 0; j < i; j++) {
                IO.print("* ");
            }
            IO.println();
        }
    }

    public void run3() {
        Scanner input = new Scanner(System.in);
        int count = 0;
        int sum = 0;

        while (input.hasNextInt()) {
            int value = input.nextInt();
            if (value == -1) {
                break;
            }
            count++;
            sum += value;
        }
        IO.println("Average: " + sum / count);
        input.close();
    }

    public static void run4() {
        /*
        Write a method named findMax that takes in a single dimensional array of ints and returns the maximum
        value in that array. You can assume the array is NOT empty (has at least 1 value)
        */

        int[] numsArray = { 1, 12, 241, 32, 34, 234, 5, 534, 4, 17, 6324 };
        int maxValue = find_max(numsArray);
        IO.println(maxValue);
    }

    public static int find_max(int[] inputArray) {
        int max = 0;
        for (int i = 0; i < inputArray.length; i++) {
            if (inputArray[i] > max) {
                max = inputArray[i];
            } else {
                continue;
            }
        }
        return max;
    }
}
