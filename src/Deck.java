import java.util.Random;

public class Deck {
	public static String[] suitsInOrder = {"clubs", "diamonds", "hearts", "spades"};
	public static Random gen = new Random();

	public int numOfCards; // contains the total number of cards in the deck
	public Card head; // contains a pointer to the card on the top of the deck

	/* 
	 * TODO: Initializes a Deck object using the inputs provided
	 */
	public Deck(int numOfCardsPerSuit, int numOfSuits) {
		/**** ADD CODE HERE ****/
		if (numOfCardsPerSuit < 1 || numOfCardsPerSuit > 13)
			throw new IllegalArgumentException("Please enter a valid number between 1 and 13");
		if (numOfSuits < 1 || numOfSuits > suitsInOrder.length)
			throw new IllegalArgumentException("Please enter a valid number of suits between 1 and " +suitsInOrder.length);

		this.head = new PlayingCard(suitsInOrder[0], 1);
		this.numOfCards ++;
		boolean skip = true;
		Card current = this.head;
		for (int suit = 0; suit < numOfSuits; suit++){
			for (int rank = 1; rank <= numOfCardsPerSuit; rank++) {
				if (!skip) {
					Card nextCard = new PlayingCard(suitsInOrder[suit], rank);
					this.doubleLinker(current, nextCard);
					current = nextCard;
					this.numOfCards ++;
				} else
					skip = false;
			}
		}
		Card redJoker = new Joker("red");
		this.doubleLinker(current, redJoker);
		Card blackJoker = new Joker("black");
		this.doubleLinker(redJoker, blackJoker);
		this.doubleLinker(blackJoker, this.head);
		this.numOfCards += 2;
	}

	private void doubleLinker (Card current, Card next) {
		current.next = next;
		next.prev = current;
	}

	/* 
	 * TODO: Implements a copy constructor for Deck using Card.getCopy().
	 * This method runs in O(n), where n is the number of cards in d.
	 */
	public Deck(Deck d) {
		/**** ADD CODE HERE ****/
		this.head = d.head.getCopy();
		Card current = this.head;
		Card counter = d.head.next;
		this.numOfCards ++;
		for (int i = 1; i < d.numOfCards; i++){
			Card next = counter.getCopy();
			this.numOfCards ++;
			this.doubleLinker(current, next);
			current = next;
			counter = counter.next;
		}
		this.doubleLinker(current, this.head);
	}

	/*
	 * For testing purposes we need a default constructor.
	 */
	public Deck() {}

	/* 
	 * TODO: Adds the specified card at the bottom of the deck. This 
	 * method runs in $O(1)$. 
	 */
	public void addCard(Card c) {
		/**** ADD CODE HERE ****/
		if (this.numOfCards == 0) {
			this.head = c;
			this.doubleLinker(c, c);
			this.numOfCards ++;
		} else {
			Card tail = this.head.prev;
			this.doubleLinker(tail, c);
			this.doubleLinker(c, head);
			this.numOfCards++;
		}
	}

	/*
	 * TODO: Shuffles the deck using the algorithm described in the pdf. 
	 * This method runs in O(n) and uses O(n) space, where n is the total 
	 * number of cards in the deck.
	 */
	public void shuffle() {
		/**** ADD CODE HERE ****/
		if (this.numOfCards != 0) {
			Card[] tempArr = new Card[this.numOfCards];
			Card counter = this.head;
			for (int num = 0; num < this.numOfCards; num++) {
				tempArr[num] = counter.getCopy();
				counter = counter.next;
			}
			for (int i = this.numOfCards - 1; i >= 0; i--) {
				int j = gen.nextInt(i + 1);
				Card swap = tempArr[i];
				tempArr[i] = tempArr[j];
				tempArr[j] = swap;
			}

			this.head = tempArr[0];
			for (int i = 1; i < this.numOfCards; i++) {
				this.doubleLinker(tempArr[i - 1], tempArr[i]);
				if (i == this.numOfCards - 1)
					this.doubleLinker(tempArr[i], this.head);
			}
		}
	}

	/*
	 * TODO: Returns a reference to the joker with the specified color in 
	 * the deck. This method runs in O(n), where n is the total number of 
	 * cards in the deck. 
	 */
	public Joker locateJoker(String color) {
		Card current = this.head;
		for (int i = 0; i < this.numOfCards; i++) {
			if (current instanceof Joker && ((Joker) current).getColor().equals(color.toLowerCase()))
				return (Joker) current;
			current = current.next;
		}
		return null;
	}
	private void moveToBottom (Card card) {
		this.doubleLinker(card.prev, card.next);
		this.doubleLinker(this.head.prev, card);
		this.doubleLinker(card, this.head);
	}

	/*
	 * TODO: Moved the specified Card, p positions down the deck. You can 
	 * assume that the input Card does belong to the deck (hence the deck is
	 * not empty). This method runs in O(p).
	 */
	public void moveCard(Card c, int p) {
		/**** ADD CODE HERE ****/
		Card current = c;
		this.doubleLinker(c.prev, c.next);
		for (int i = 0; i < p; i++) {
			current = current.next;
		}
		this.doubleLinker(c, current.next);
		this.doubleLinker(current, c);
	}

	/*
	 * TODO: Performs a triple cut on the deck using the two input cards. You 
	 * can assume that the input cards belong to the deck and the first one is 
	 * nearest to the top of the deck. This method runs in O(1)
	 */
	public void tripleCut(Card firstCard, Card secondCard) {
		/**** ADD CODE HERE ****/

		if (firstCard == this.head) {
			this.head = secondCard.next;
		} else if (secondCard.next == this.head) {
			this.head = firstCard;
		} else {
			Card newHead = secondCard.next;
			Card newTail = firstCard.prev;
			this.doubleLinker(this.head.prev, firstCard);
			this.doubleLinker(secondCard, this.head);
			this.doubleLinker(newTail, newHead);
			this.head = newHead;
		}
	}

	/*
	 * TODO: Performs a count cut on the deck. Note that if the value of the 
	 * bottom card is equal to a multiple of the number of cards in the deck, 
	 * then the method should not do anything. This method runs in O(n).
	 */
	public void countCut() {
		/**** ADD CODE HERE ****/
		Card tail = this.head.prev;
		int count = tail.getValue() % this.numOfCards;
		if (count != 0 && count != numOfCards - 1) {
			Card current = this.head;
			for (int i = 0; i < count; i++) {
				current = current.next;
			}
			Card newHead = current;
			this.doubleLinker(tail.prev, this.head);
			this.doubleLinker(current.prev, tail);
			this.doubleLinker(tail, newHead);
			this.head = newHead;

		}
	}

	/*
	 * TODO: Returns the card that can be found by looking at the value of the 
	 * card on the top of the deck, and counting down that many cards. If the 
	 * card found is a Joker, then the method returns null, otherwise it returns
	 * the Card found. This method runs in O(n).
	 */
	public Card lookUpCard() {
		/**** ADD CODE HERE ****/
		int count = this.head.getValue() % this.numOfCards;
		Card current = this.head;
		for (int i = 0; i < count; i++)
			current = current.next;
		if (current instanceof Joker)
			return null;
		return current;
	}

	/*
	 * TODO: Uses the Solitaire algorithm to generate one value for the keystream 
	 * using this deck. This method runs in O(n).
	 */
	public int generateNextKeystreamValue() {
		/**** ADD CODE HERE ****/
		this.moveCard(this.locateJoker("red"), 1);
		this.moveCard(this.locateJoker("black"), 2);
		Card firstJoker = this.firstJoker()[0];
		Card secondJoker = this.firstJoker()[1];
		this.tripleCut(firstJoker, secondJoker);
		this.countCut();
		Card temp = this.lookUpCard();
		while (temp == null)
			return this.generateNextKeystreamValue();
		return temp.getValue();
	}

	private Joker[] firstJoker() {
		Joker BJ = this.locateJoker("black");
		Joker RJ = this.locateJoker("red");
		Card current = this.head;
		while (true){
			if (current == BJ)
				return new Joker[]{BJ, RJ};
			if (current == RJ)
				return new Joker[]{RJ, BJ};
			current = current.next;
		}
	}


	public abstract class Card { 
		public Card next;
		public Card prev;

		public abstract Card getCopy();
		public abstract int getValue();

	}

	public class PlayingCard extends Card {
		public String suit;
		public int rank;

		public PlayingCard(String s, int r) {
			this.suit = s.toLowerCase();
			this.rank = r;
		}

		public String toString() {
			String info = "";
			if (this.rank == 1) {
				//info += "Ace";
				info += "A";
			} else if (this.rank > 10) {
				String[] cards = {"Jack", "Queen", "King"};
				//info += cards[this.rank - 11];
				info += cards[this.rank - 11].charAt(0);
			} else {
				info += this.rank;
			}
			//info += " of " + this.suit;
			info = (info + this.suit.charAt(0)).toUpperCase();
			return info;
		}

		public PlayingCard getCopy() {
			return new PlayingCard(this.suit, this.rank);   
		}

		public int getValue() {
			int i;
			for (i = 0; i < suitsInOrder.length; i++) {
				if (this.suit.equals(suitsInOrder[i]))
					break;
			}

			return this.rank + 13*i;
		}

	}

	public class Joker extends Card{
		public String redOrBlack;

		public Joker(String c) {
			if (!c.equalsIgnoreCase("red") && !c.equalsIgnoreCase("black")) 
				throw new IllegalArgumentException("Jokers can only be red or black"); 

			this.redOrBlack = c.toLowerCase();
		}

		public String toString() {
			//return this.redOrBlack + " Joker";
			return (this.redOrBlack.charAt(0) + "J").toUpperCase();
		}

		public Joker getCopy() {
			return new Joker(this.redOrBlack);
		}


		public int getValue() {
			return numOfCards - 1;
		}

		public String getColor() {
			return this.redOrBlack;
		}
	}

}
