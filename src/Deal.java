import java.util.ArrayList;

public class Deal {
    public static void dealCards(ArrayList<Card> deck, int num) {
        if (deck.isEmpty()) {
            System.out.println("Deck is empty. Create a deck first.");
            return;
        }
        if (num > deck.size()) {
            System.out.println("Not enough cards left in the deck.");
            return;
        }

        System.out.println("Dealt cards:");
        for (int i = 0; i < num; i++) {
            Card dealt = deck.remove(0); // remove from top
            System.out.println(dealt);
        }
        System.out.println(num + " card(s) dealt. " + deck.size() + " card(s) left.");
    }
}
