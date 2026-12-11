/* makes a deck
 * 52 cards
 * with inner method
 */
public class DeckofCards {
	
	String[] suits = {"Clubs", "Spades", "Hearts", "Diamonds"}; //all suits
	String[] values = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"}; // all values
	
	String[] cards = new String[52]; // new array of length 52 for all cards
	int k = 0; //index in which newly formed suit+value strings are going to go in cards array
	public String[] makeDeck() { // method to make deck
		for (int i=0; i<4; i++) { // for loop
			for (int j=0; j<13; j++) { // nested for loop
				cards[k] = values[j] + " of " + suits[i]; // concatenation of strings
				k++;
		
			}
		}
		return cards; // return array
	}
	
}
