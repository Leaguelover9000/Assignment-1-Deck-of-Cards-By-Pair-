import java.util.ArrayList;

public class Create {
    public static ArrayList<Card> createDeck() {
        ArrayList<Card> deck = new ArrayList<>();
        String[] suits = {"Cloves", "Diamond", "Heart", "Spade"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Ace", "Jack", "Queen", "King"};

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(new Card(suit, rank));
            }
        }
        System.out.println("Deck created with 52 cards.");
        return deck;
    }
}
