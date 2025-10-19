package chapter;

import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
        int userNumber;

        // Prompt the user until a valid number is entered
        do {
            System.out.print("Enter a number between 30 and 70: ");
            userNumber = input.nextInt();

            if (userNumber < 30 || userNumber > 70) {
                System.out.println("The value is out of range, please reenter.");
            }
        } while (userNumber < 30 || userNumber > 70);
        System.out.println("You entered: " + userNumber);

        // Count how many random numbers are >= userNumber
        int count = 0;

        for (int i = 0; i < 100; i++) {
            int randomNumber = (int)(Math.random() * 101); // 0 to 100
            if (randomNumber >= userNumber) {
                count++;
            }
        }

        // Print final result
        System.out.println("There are " + count + " random numbers larger than " + userNumber + ".");

        input.close();
    }
}
