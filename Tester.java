/*tested deck of cards make deck method
 * main method
 */
 public class Tester {
	public static void main(String[] args) {
		
		DeckofCards d1 = new DeckofCards(); // call constructor
		String[] cards = d1.makeDeck(); // call method
		for (int l = 0; l < cards.length; l++){
			System.out.println(cards[l]); // print out all values in array
		}
	}

}
