package cards;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Класс, представляющий колоду
 */
public class Deck {
    private final List<Card> cards;

    public Deck() {
        this.cards = new ArrayList<>();
        initializeDeck();
    }

    public void initializeDeck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
        shuffleDeck();
    }

    private void shuffleDeck() {
        Collections.shuffle(cards);
    }

    public List<Card> getCards(int amount) {
        int actualAmount = Math.min(amount, cards.size());
        return new ArrayList<>(cards.subList(0, actualAmount));
    }

    public void printDeck(List<Card> cards) {
        StringBuilder result = new StringBuilder(" ");

        for (Card card : cards) {
            result.append(card.toString()).append(" ");
        }

        System.out.println(result.toString());
    }
}
