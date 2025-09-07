import java.util.ArrayList;

public class Game {
    private Deck deck;
    private Dealer dealer;
    private ArrayList<Player> players;

    // instance vars;

    public Game() {
        deck = new Deck();
        deck.shuffle(); // Shuffle at game start
        dealer = new Dealer();
        players = new ArrayList<>();
    
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void startGame(){
        firstDeal();
        playTurn();
    }
    
    
    public void firstDeal() {
        System.out.println("Starting Game");

        //deal 2 cards to player and dealer
        for (Player player : players) {
            player.hit(deck.dealCard());
            player.hit(deck.dealCard());
            System.out.println(player.getName() + "'s Hand: " + player.getHand()); 
        }
        
        dealer.hit(deck.dealCard());
        Card hiddenCard = deck.dealCard();
        System.out.println("Dealer's Visible Hand: " + dealer.getHand());


    }
    public void playTurn(){
        // Player Turn
        for (Player player : players) {
            if (player instanceof HumanPlayer) {
                ((HumanPlayer) player).play(deck);
            }
        }

        // Reveal Dealer’s Full Hand
        System.out.println("Dealer reveals hidden card...");
        System.out.println("Dealer's Full Hand: " + dealer.getHand());

        // Dealer Turn 
        dealer.play(deck);
        System.out.println("Dealer's Hand: " + dealer.getHand());

        // Determine Winner
        determineWinner();
    
    }

    public void determineWinner() {
        int dealerScore = dealer.getScore();
        System.out.println("\nDealer Final Score: " + dealerScore);

        for (Player player : players) {
            int playerScore = player.getScore();
            System.out.println(player.getClass().getSimpleName() + " Final Score: " + playerScore);
            if (player.isBust()) {
                System.out.println("Player loses.");
            } else if (dealer.isBust() || playerScore > dealerScore) {
                System.out.println("Player wins!");
            } else if (playerScore == dealerScore) {
                System.out.println("It's a tie!");
            } else {
                System.out.println("Player loses.");
            }
        }
    }
    public static void main(String[] args) {
        Game game = new Game();
        game.addPlayer(new HumanPlayer("Player 1"));
        game.startGame();
    }
}