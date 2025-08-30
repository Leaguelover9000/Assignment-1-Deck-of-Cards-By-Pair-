import java.util.ArrayList;
import java.util.Collections;

public class Shuffle {
    public static void shuffleDeck(ArrayList<Card> deck) {
        if (deck.isEmpty()) {
            System.out.println("Deck is empty. Create a deck first.");
            return;
        }
        Collections.shuffle(deck);
        System.out.println("Deck shuffled.");
    }
}
