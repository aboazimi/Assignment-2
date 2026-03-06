import java.util.Random;

public class main {
    public static void main(String[] args){
        Deck myDeck = new Deck(5,4);
        Deck.Card current = myDeck.head;
        for (int i = 0; i < myDeck.numOfCards; i++) {
            System.out.print(current + " ");
            current = current.next;
        }
        myDeck.tripleCut();
        myDeck.countCut();
        System.out.println();
        current = myDeck.head;
        for (int i = 0; i < myDeck.numOfCards; i++) {

            System.out.print(current + " ");
            current = current.next;
        }
        SolitaireCipher cipher = new SolitaireCipher(myDeck);
        System.out.println();
        String encoded = cipher.decode ("ZPUSJPPTYQVABOPNPSCRVMLJWBMMCEPYGVQLWCEWDIY");
        System.out.println(encoded);



// FIX GENERATOR, INFINITE LOOP FOR SOME RSN














    }
}
