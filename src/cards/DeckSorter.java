package cards;

import java.util.ArrayList;
import java.util.List;

public class DeckSorter {
    List<Card> deck;

    public DeckSorter(List<Card> deck) {
        this.deck = deck;
    }

    public static List<Card> sortDeckByValue(List<Card> deck) {
        List<Card> sortedDeck = new ArrayList<>(deck);
        int n = sortedDeck.size();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (sortedDeck.get(j).getUniqueValue() > sortedDeck.get(j + 1).getUniqueValue()) {
                    Card swap = sortedDeck.get(j);
                    sortedDeck.set(j, sortedDeck.get(j + 1));
                    sortedDeck.set(j + 1, swap);
                }
            }
        }

        return sortedDeck;
    }
}
