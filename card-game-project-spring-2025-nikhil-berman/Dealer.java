public class Dealer extends Player {
    
    public Dealer() {
        super("Dealer");
    }

    public void play (Deck deck) {
        while(getScore() < 17) {
            hit(deck.dealCard());
        }
    }

}
