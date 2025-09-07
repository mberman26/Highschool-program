import java.util.*;

public class Hand {
    
    private ArrayList<Card> cards;
    private int score;

    public Hand() {
        this.cards = new ArrayList<>();
    }
    // stores the hand of two cards in an arraylist
    public void addCard(Card card) {
        cards.add(card);
        score = calculateScore();
    }

    public int calculateScore() {
        
        int total = 0;
        int totalAces = 0;

        for (Card card : cards){
            total += card.getValue();
            
            if (card.getRank().equals("Ace")){
                totalAces++;
            }
        }
        //collects a count of the amnt of aces present in the hand

        while (total > 21 && totalAces > 0){
                total -= 10;
                totalAces--;
        }

        score = total;
        return total;
    }

    public Boolean isBust() {
        return calculateScore() > 21;
    }

    public ArrayList<Card> getCards() { 
        return cards;
    }

    public String toString() {
        return cards.toString() + " (Score: " + calculateScore() + ")";
    }

    //outputs the score
}
