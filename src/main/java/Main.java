import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Blackjack!");

        // Get player names
        System.out.print("Enter player 1 name: ");
        String name1 = scanner.nextLine();

        System.out.print("Enter player 2 name: ");
        String name2 = scanner.nextLine();

        // Create two players
        Hand player1 = new Hand(name1);
        Hand player2 = new Hand(name2);

        // Create and shuffle the deck
        Deck deck = new Deck();
        deck.shuffle();

        // Deal two cards to each player
        for (int i = 0; i < 2; i++) {
            player1.deal(deck.deal());
            player2.deal(deck.deal());
        }

        // Display player 1 cards
        System.out.println("\n" + player1.getPlayerName());
        player1.displayCards();
        int score1 = player1.getValue();
        System.out.println("Total points: " + score1);

        // Display player 2 cards
        System.out.println("\n" + player2.getPlayerName());
        player2.displayCards();
        int score2 = player2.getValue();
        System.out.println("Total points: " + score2);

        // Determine the winner
        System.out.println("\nGame result:");

        if (score1 > 21 && score2 > 21) {
            System.out.println("Both players lose!");
        } else if (score1 > 21) {
            System.out.println(name2 + " wins!");
        } else if (score2 > 21) {
            System.out.println(name1 + " wins!");
        } else if (score1 > score2) {
            System.out.println(name1 + " wins!");
        } else if (score2 > score1) {
            System.out.println(name2 + " wins!");
        } else {
            System.out.println("It's a tie!");
        }

        scanner.close();
    }
}