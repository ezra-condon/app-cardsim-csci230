package edu.cofc.cs.cardsim;

public abstract class LinkedList {
    protected Card first;
    protected int size;

    public LinkedList(){
        size = 0;
        first = null;
    }

    public int getSize(){
        return size;
    }

    public Card getFirst(){
        return first;
    }

    public void add(Card card){
        if (first == null){
            first = card;
        }else {
            Card current = first;

            while(current.next != null){
                current = current.next;
            }

            current.next = card;
        }
        card.next = null;
        size++;
    }
}
