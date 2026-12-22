public class Card {


    private String suit;
    private String value;
    private boolean faceUp;

    // Set the starting values for a new card
    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
        this.faceUp = true;
    }

    // Get the suit if the card is face up
    public String getSuit() {
        if (this.faceUp) {
            return this.suit;
        } else {
            // Hide the suit
            return "#";
        }
    }

    // Get the value if the card is face up
    public String getValue() {
        if (this.faceUp) {
            return this.value;
        } else {
            // Hide the value
            return "#";
        }
    }

    // Check if the card is face up
    public boolean isFaceUp() {
        return this.faceUp;
    }

    // Turn the card over
    public void flip() {
        this.faceUp = !this.faceUp;
    }

    // Get the points for this card
    public int getPointValue() {

        // A face-down card gives zero points
        if (!this.faceUp) {
            return 0;
        }

        switch (this.value) {

            // Convert a number from String to int
            case "2", "3", "4", "5", "6", "7", "8", "9", "10":
                return Integer.parseInt(this.value);

            // Jack, Queen and King give 10 points
            case "J", "Q", "K":
                return 10;

            // Ace gives 11 points
            case "A":
                return 11;

            // Stop if the card value is unknown
            default:
                throw new IllegalArgumentException("Unknown card value");
        }
    }
}