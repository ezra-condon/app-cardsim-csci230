package edu.cofc.cs.cardsim;
import java.util.Scanner;
/**
 * @author 
 * Ezra Condon (ezra-condon)
 * Nicholas Simons (simons6288)
 * Zaniyah Ward (zaniyah-w)
 */
public class App {
    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();

        Hand player_hand = new Hand();
        player_hand.drawCard(deck.draw());
        System.out.println("\n\n");
        System.out.println("Your hand total is: "+player_hand.getValue());

        Hand dealer_hand = new Hand();
        dealer_hand.drawCard(deck.draw());
        int facedownVal = dealer_hand.getValue();
        System.out.println("The dealer draws a face-down card.");

        player_hand.drawCard(deck.draw());
        System.out.println("Your hand total is: "+player_hand.getValue());

        dealer_hand.drawCard(deck.draw());
        System.out.println("Dealer's visible hand total is: "+(dealer_hand.getValue()-facedownVal));

        //iterating upon player and requests if player wants to continue drawing cards or not
        while (!player_hand.isBusted() && !player_hand.isBlackjack()) {
            System.out.print("Your hand total is: " + player_hand.getValue() + ". Hit or Stay: ");
            String input = scanner.nextLine();
            System.out.println();
            if (input.equalsIgnoreCase("Hit")) {
                player_hand.drawCard(deck.draw());
            }
            if (input.equalsIgnoreCase("Stay")) {
                break;
            }
        }
        System.out.println("Player hand total is: " + player_hand.getValue() + ".");
        
        //loops through the dealer until their total hand is greater or equal to 16
        while (!dealer_hand.isBusted() && !dealer_hand.isBlackjack()) {
            dealer_hand.drawCard(deck.draw());
            if (dealer_hand.getValue() >= 16) {
                break;
            }
        }
        System.out.println("Dealer hand total is: " + dealer_hand.getValue() + ".");

        //determines the winner if player or dealer have the greater total value over the other
        //or if one have either busted or achieved blackjack

        if(player_hand.isBusted()){ //added as the game might award an improper victory
            System.out.println("You lost!");
        }
        if ((player_hand.getValue() > dealer_hand.getValue()) || player_hand.isBlackjack() || dealer_hand.isBusted()){
            System.out.println("You won!");
            System.exit(0);
        }
        else {
            System.out.println("You lost!");
            System.exit(0);
        }
    }

}

