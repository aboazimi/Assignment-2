public class main {
    public static void main(String[] args){
        Deck holy = new Deck(4,3);
        Deck myDeck = new Deck(holy);
        //myDeck.shuffle();
        System.out.print(myDeck.head + " ");
        Deck.Card current = myDeck.head;
        for (int i = 1; i < myDeck.numOfCards; i++){
            current = current.next;
            System.out.print(current + " ");
        }
        myDeck.countCut();
        System.out.println("");
        System.out.print(myDeck.head + " ");
        current = myDeck.head;
        for (int i = 1; i < myDeck.numOfCards; i++){
            current = current.next;
            System.out.print(current + " ");
        }


    }
}
