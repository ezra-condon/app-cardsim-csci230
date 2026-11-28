package edu.cofc.cs.cardsim;

public class Deck extends LinkedList {

    private void shuffle(){
    ////
    }

    public Deck(){
        populateDeck();
        shuffle();
    }

    private void populateDeck(){
        for(Card.Suit suit:Card.Suit.values()){
            for(Card.Rank rank: Card.Rank.values()){
                add(new Card(suit.name(), rank.name(), size));
            }

        }
    }
}
