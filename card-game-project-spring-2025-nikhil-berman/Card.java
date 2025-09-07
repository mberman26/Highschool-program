public class Card {

    private String rank;
    private String suit;
    private int value;

    public Card(String rank, String suit, int value) {
        this.rank = rank;
        this.suit = suit;
        this.value = value;
    }

    public int getValue(){
        return value;
    }
    //returns value of the card

    public String getRank(){
        return rank;
    }

    public String toString() {
        return rank + " of " + suit;
    }

}
