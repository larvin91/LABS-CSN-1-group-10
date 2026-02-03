import java.util.Random;
import java.util.Scanner;

public class Question4 {

	static int playGuessingGame() {
		Random rand = new Random();
		int target = rand.nextInt(10) + 1; // 1-10
		Scanner scanner = new Scanner(System.in);
		int attempts = 0;

		while (true) {
			System.out.print("Guess a number (1-10): ");
			int guess = scanner.nextInt();
			attempts++;

			if (guess < target) {
				System.out.println("Too low. Try again.");
			} else if (guess > target) {
				System.out.println("Too high. Try again.");
			} else {
				System.out.println("Correct!");
				break;
			}
		}

		scanner.close();
		return attempts;
	}

	public static void main(String[] args) {
		int attempts = playGuessingGame();
		System.out.println("You guessed the number in " + attempts + " attempts.");
	}
}
