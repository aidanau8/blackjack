import java.util.ArrayList;

public class Hand {

    private String playerName;
    private ArrayList<Card> cards;

    // Create an empty hand for a player
    public Hand(String playerName) {
        this.playerName = playerName;
        this.cards = new ArrayList<>();
    }

    // Get the player's name
    public String getPlayerName() {
        return playerName;
    }

    // Add a card to the player's hand
    public void deal(Card card) {
        cards.add(card);
    }

    // Calculate the total points
    public int getValue() {
        int total = 0;

        for (Card card : cards) {
            total += card.getPointValue();
        }

        return total;
    }

    // Display the player's cards
    public void displayCards() {
        for (Card card : cards) {
            System.out.println(card.getValue()
                    + " of " + card.getSuit());
        }
    }
}