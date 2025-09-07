import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner ki = new Scanner(System.in);
    //human player IS-A player
    public HumanPlayer(String name) {
        super(name);
    }

    
    public boolean play(Deck deck) {
        while (true){
            String command;
            char c;

            System.out.println(" (H)it or (S)tand? ");
            command = ki.next().toUpperCase();
            c = command.charAt(0);
            //takes user into whether to hit or stand
            if ( c == 'H' ) {
                hit(deck.dealCard());
                System.out.println(getName() + "'s New Hand: " + getHand());
                if (isBust()){
                    System.out.println(getName() + " has busted!");
                    return false;
                }
                if (getScore() == 21){
                    System.out.println(getName() + " has Blackjack!");
                    return true;
                }
            }
            //returns and prints to the human player
            else if (c == 'S') {
                return true;
            }
            else {
                System.out.println("Invalid input. Please enter 'H' or 'S'.");            }
        }
    }
}
