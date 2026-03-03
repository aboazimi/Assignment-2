public class main {
    public static void main(String[] args){
        Deck myDeck = new Deck(4,3);
        System.out.print(myDeck.head + " ");
        Deck.Card current = myDeck.head;
        for (int i = 1; i < myDeck.numOfCards; i++){
            current = current.next;
            System.out.print(current + " ");
        }

    }
}
