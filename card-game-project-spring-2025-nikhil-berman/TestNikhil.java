import static org.junit.Assert.*;
import java.util.*;

import java.util.List;

import org.junit.Test;

public class TestNikhil {


    @Test
    public void testGetRank() {
        Card card = new Card("King", "Hearts", 13);
        assertEquals("Should return King", "King", card.getRank());
    }

    @Test
    public void testHandIsBust() {
        Hand hand = new Hand();
        hand.addCard(new Card("Queen", "Hearts", 10));
        hand.addCard(new Card("Jack", "Spades", 10));
        hand.addCard(new Card("5", "Clubs", 5));
        assertTrue(hand.isBust());
    }

    @Test
    public void testBust() {
        Hand hand = new Hand();
        hand.addCard(new Card("Queen", "Diamonds", 10));
        assertTrue("Hand should be bust as total score is above 21.", hand.isBust());
    }

    @Test
    public void testPlayerHit() {
        Player player = new HumanPlayer("Test");
        player.hit(new Card("7", "Clubs", 7));
        assertEquals(7, player.getScore());
        assertFalse(player.isBust());
    }


    @Test
    public void testDealerHit() {
        Dealer dealer = new Dealer();
        Deck deck = new Deck();
        dealer.hit(new Card("2", "Hearts", 2));
        dealer.hit(new Card("3", "Hearts", 3));
        dealer.play(deck);
        assertTrue(dealer.getScore() >= 17);
    }
}


