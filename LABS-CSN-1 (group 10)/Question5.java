import java.util.Scanner;
import java.time.Year;

public class Question5 {

	static void sayHello() {
		System.out.println("Hello!");
	}

	static void showYear() {
		int year = Year.now().getValue();
		System.out.println("Current year: " + year);
	}

	static void showMenu() {
		Scanner scanner = new Scanner(System.in);
		int choice;
		do {
			System.out.println("\nMenu:");
			System.out.println("1. Say Hello");
			System.out.println("2. Show Current Year");
			System.out.println("3. Exit");
			System.out.print("Enter choice: ");
			choice = scanner.nextInt();

			switch (choice) {
				case 1:
					sayHello();
					break;
				case 2:
					showYear();
					break;
				case 3:
					System.out.println("Exiting menu.");
					break;
				default:
					System.out.println("Invalid choice. Try again.");
			}
		} while (choice != 3);

		scanner.close();
	}

	public static void main(String[] args) {
		showMenu();
	}
}
