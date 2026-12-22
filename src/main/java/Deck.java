import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    private ArrayList<Card> cards;

    // Create a deck of 52 cards
    public Deck() {

        cards = new ArrayList<>();

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        String[] values = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "J", "Q", "K", "A"
        };

        for (String suit : suits) {
            for (String value : values) {
                cards.add(new Card(suit, value));
            }
        }
    }
    // Shuffle the deck
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Deal one card from the deck
    public Card deal() {
        return cards.remove(0);
    }
}