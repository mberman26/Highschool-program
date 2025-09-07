public abstract class Player {
    //inhereted by humanplayer
    private Hand hand;
    private String name;
    
    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }
    
    public void hit(Card card) {
        hand.addCard(card);
        System.out.println(getName() + " gets " + card + ". New Hand: " + hand);
    }
    
    public void stand() {
        System.out.println("Player stands with a score of " + hand.calculateScore());
    }

    public boolean isBust() {
        return hand.isBust();
    }

    public Hand getHand() {
        return hand;
    }

    public int getScore() {
        return hand.calculateScore();
    }

    public String getName() { 
        return (name != null) ? name : "Unknown Player";
    }
}
