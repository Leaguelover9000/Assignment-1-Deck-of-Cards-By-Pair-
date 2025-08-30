import java.util.ArrayList;

public class Display {
    public static void displayDeck(ArrayList<Card> deck) {
        if (deck.isEmpty()) {
            System.out.println("Deck is empty.");
            return;
        }
        for (Card card : deck) {
            System.out.println(card);
        }
        System.out.println("Total cards remaining: " + deck.size());
    }
}

