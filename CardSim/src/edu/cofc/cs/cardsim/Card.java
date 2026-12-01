package edu.cofc.cs.cardsim;

public class Card {
    public String suit;
    public String rank;
    public Card next;
    public Card previous;

    public enum Suit{HEARTS, DIAMONDS, SPADES, CLUBS};

    public enum Rank{ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING}

    public Card(String suit, String rank, int value){
        this.suit = suit;
        this.rank = rank;   
    }

    public String getSuit(){
        return suit;
    }

    public String getRank(){
        return rank;
    }

    public int getValue(){
        return switch (rank) {
            case "JACK" -> 10;
            case "QUEEN" -> 10;
            case "KING" -> 10;
            case "TEN" -> 10;
            case "NINE" -> 9;
            case "EIGHT" -> 8;
            case "SEVEN" -> 7;
            case "SIX" -> 6;
            case "FIVE" -> 5;
            case "FOUR" -> 4;
            case "THREE" -> 3;
            case "TWO" -> 2;
            default -> 1;
        };
    }

    @Override 
    public String toString(){
        return rank + " of " + suit;
    }
}
