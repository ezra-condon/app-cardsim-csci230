package edu.cofc.cs.cardsim;

public class Card {
    public String suit;
    public String rank;
    private int value;
    public Card next;

    public enum Suit{HEARTS, DIAMONDS, SPADES, CLUBS};

    public enum Rank{ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING, JOKER}

    public Card(String suit, String rank, int value){
        this.suit = suit;
        this.rank = rank;   
        this.value = value;
    }

    public String getSuit(){
        return suit;
    }

    public String getRank(){
        return rank;
    }

    public int getValue(){
        return value;
    }

    public String toString(){
        return rank + " of " + suit;
    }
}
