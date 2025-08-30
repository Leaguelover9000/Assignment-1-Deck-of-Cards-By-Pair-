import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Card> deck = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Create Deck");
            System.out.println("2. Shuffle Deck");
            System.out.println("3. Deal Cards");
            System.out.println("4. Display Deck");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: // Create
                    deck = Create.createDeck();
                    break;
                case 2: // Shuffle
                    Shuffle.shuffleDeck(deck);
                    break;
                case 3: // Deal
                    System.out.print("How many cards to deal? ");
                    int num = sc.nextInt();
                    Deal.dealCards(deck, num);
                    break;
                case 4: // Display
                    Display.displayDeck(deck);
                    break;
                case 5: // Exit
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}