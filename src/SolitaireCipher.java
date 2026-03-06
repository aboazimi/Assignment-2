public class SolitaireCipher {
	public Deck key;

	public SolitaireCipher (Deck key) {
		this.key = new Deck(key); // deep copy of the deck
	}

    /*
	 * TODO: Generates a keystream of the given size
	 */
	public int[] getKeystream(int size) {
		/**** ADD CODE HERE ****/
		int[] keyStream = new int[size];
		for (int i = 0; i < size; i++) {
			keyStream[i] = key.generateNextKeystreamValue();
		}
		return keyStream;
	}

	/* 
	 * TODO: Encodes the input message using the algorithm described in the pdf.
	 */
	public String encode(String msg) {
		/**** ADD CODE HERE ****/
		String cleanedMsg = "";
		msg  = msg.toUpperCase();
		for (int i = 0; i < msg.length(); i++) {
			char c = msg.charAt(i);
			if (c >= 'A' && c <= 'Z')
				cleanedMsg += msg.charAt(i);
		}
		String encoded = "";
		int [] keyStream = this.getKeystream(cleanedMsg.length());
		for (int i = 0; i < cleanedMsg.length(); i++) {
			encoded += (char) ('A' + (((keyStream[i] % 26) + cleanedMsg.charAt(i) - 'A') %26));
		}

		return encoded;
	}

	/* 
	 * TODO: Decodes the input message using the algorithm described in the pdf.
	 */
	public String decode(String msg) {
		/**** ADD CODE HERE ****/
		int[] keyStream = getKeystream(msg.length());
		String decoded = "";
		for (int i = 0; i < msg.length(); i++) {
			decoded += (char) ('A' + (((msg.charAt(i) - (keyStream[i] % 26) - 'A' +26) %26)));
		}
		return decoded;
	}

}
