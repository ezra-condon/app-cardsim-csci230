package edu.cofc.cs.cardsim;
import java.util.Random;

public class Deck extends LinkedList {

    public void shuffle(){
        if(size>0){
            //put linked list into an array
            Card[] oldArray = new Card[size];
            Card currentCard = getFirst();
            for(int i = 0; i < size; i++){
                oldArray[i] = currentCard;
                currentCard = currentCard.next;
            }

            //shuffle array
            Random rand = new Random();
            Card[] newArray = new Card[size];
            for(int i = 0; i < size;){
                int fillSlot = rand.nextInt(size);
                if(newArray[fillSlot]==null){
                    newArray[fillSlot] = oldArray[i];
                    i++;
                }
            }

            //put back into linked list
            currentCard = newArray[0];
            first = newArray[0];
            for(int i = 1; i < size; i++){
                currentCard.next = newArray[i];
                currentCard = newArray[i];
            }
            currentCard.next = null;
        }
    }

    public Card draw(){
        Card drawnCard = first;
        first = first.next;
        size--;
        return drawnCard;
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
