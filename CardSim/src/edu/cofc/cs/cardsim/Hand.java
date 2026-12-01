package edu.cofc.cs.cardsim;

public class Hand {
    private Card[] hand;
    private int nextSlot;
    public Hand(){
        hand = new Card[11]; //theoretical maximum of 11 cards in a hand (four aces, four 2's, three 3's)
        nextSlot = 0;
    }
    public Card[] getHand(){
        return hand;
    }
    public void drawCard(Card newCard){ //adds card to next open slot
        hand[nextSlot] = newCard;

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

    //public void sortHand() //possibly use a sort function here to periodically sort hand?

    //public boolean isBusted() //to check if a hand's total card value is over 21
    //int totalValue = 0;
    //for(int i = 0; i < 11; i++){ //counts throught the cards in a hand
    //    if(hand[i]!=null){
    //        totalValue += hand[i].getValue();        
    //        }
    //    }
    //if(totalValue > 21){
    //    return true;
    //    }
    //return false;

    //public boolean isBlackjack() //to check if a hand's total card value is 21
    //                               or the first two cards in the hand is, but not only, an ace and a ten or face card
    //int totalValue = 0;
    //for(int i = 0; i < 11; i++){ //counts throught the cards in a hand
    //    if(hand[i]!=null){
    //        totalValue += hand[i].getValue();        
    //        }
    //    }
    //if(hand[0].getRank() == ACE && hand[1].getRank() == (TEN || JACK || QUEEN || KING)){
    //    return true;
    //    }
    //if(hand[0].getRank() == (TEN || JACK || QUEEN || KING) && hand[1].getRank() == ACE){
    //    return true;
    //    }
    //else if(totalValue == 21){
    //    return true;
    //    }
    //return false;
}
