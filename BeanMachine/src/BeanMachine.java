import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class BeanMachine {

    public static void main(String[] args) {
        int ballAmount;
        int slotAmount;

        Scanner input = new Scanner(System.in);

                while (true) {
                    System.out.print("Enter the number of balls for the bean machine: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Error, please enter a valid number");
                        input.nextLine();
                        continue;
                    }

                    ballAmount = input.nextInt();

                    if (ballAmount <= 0) {
                        System.out.println("Error: please enter a number greater than 0");
                        input.nextLine();
                        continue;
                    }
                    break;

                }

                while(true) {
                    System.out.print("Enter the number of slots for the bean machine: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Error, please enter a valid number");
                        input.nextLine();
                        continue;
                    }
                    slotAmount = input.nextInt();

                    if (slotAmount <= 0) {
                        System.out.println("Error: please enter a number greater than 0");
                        input.nextLine();
                        continue;
                    }

                    break;


                }

        int[] slots = new int[slotAmount];
        int maxHeight = 0;

        // Ball Simulation
        Random rand = new Random();
        for (int i = 0; i < ballAmount; i++) {
            int rightCount = 0;

            for (int j = 0; j < slotAmount - 1; j++) {
                int num = rand.nextInt(0, 100);

                if (num >= 50) {
                    rightCount++;
                    System.out.print("R");
                } else {
                    System.out.print("L");
                }
            }

            System.out.println();
            slots[rightCount]++;
            maxHeight = Math.max(maxHeight, slots[rightCount]);
        }

        System.out.println();
        // Histogram
        for (int i = maxHeight; i > 0; i--) {
            for (int j = 0; j < slots.length; j++) {
                if (slots[j] >= i) {
                    System.out.print("O ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        // Print slot numbers
        for (int i = 0; i < slotAmount; i++) {
            System.out.print("- ");
        }
        System.out.println();

        // Slot numbers
        for (int i = 0; i < slotAmount; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        input.close();
    }
}
