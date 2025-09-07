import java.util.*; 

public class Deck {

    private ArrayList<Card> cards;
    private int idx = 0;

    public Deck() {
        
        cards = new ArrayList<>();
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        int[] values = {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11};

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++){
                cards.add(new Card(ranks[i], suit, values[i]));
            }
        }
    }
    //creates an arraylist of every card possibility
    public void shuffle() {
        Collections.shuffle(cards);
    }

    //deals zero index
    public Card dealCard() {
        if (idx >= cards.size()) {
            System.out.println("Deck is empty! No more cards.");
            return null;
        }
        return cards.get(idx++);
        //deals cards
    }
}
