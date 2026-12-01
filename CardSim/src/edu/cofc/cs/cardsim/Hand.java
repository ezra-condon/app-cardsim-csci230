package edu.cofc.cs.cardsim;

public class Hand {
    private Card[] hand;
    private int nextSlot;
    private int size;
    public boolean softHand;

    public Hand(){
        hand = new Card[11]; //theoretical maximum of 11 cards in a hand (four aces, four 2's, three 3's)
        nextSlot = 0;
        size = 0;
        softHand = false;
    }
    public Card[] getHand(){
        return hand;
    }

    public void drawCard(Card newCard){ //adds card to next open slot
        hand[nextSlot] = newCard;
        size++;
        for(int i = 0; i < 11; i++){ //redirects nextSlot to next open array spot
            if(hand[i]==null){
                nextSlot = i;
                return;
            }
        }
        
    }

    public void removeCard(int index){
        hand[index] = null;
        nextSlot = index;
    }

    public int getValue(){
        int value = 0;
        int aceCount = 0;
        for(int i = 0; i < size; i++){
            if(hand[i].getRank().equals("ACE")){
                aceCount++;
            }
            value = value + hand[i].getValue();

        }
        while(aceCount > 0){
            if(value < 12){
                value = value + 10;
                softHand = true;
            }
            aceCount--;
        }
        return value;
    }
}
