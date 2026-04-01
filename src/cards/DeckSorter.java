package cards;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс для сортировки колоды карт.
 * Предоставляет метод для упорядочивания карт по их уникальному значению
 * (масть + ранг) с использованием алгоритма пузырьковой сортировки.
 *
 * <p>Порядок сортировки: сначала по масти (пики → червы → бубны → трефы),
 * затем по рангу (от 2 до туза).</p>
 *
 * @version 1.0
 */
public class DeckSorter {
    public static List<Card> sortDeckByValue(List<Card> deck) {
        if (deck == null) {
            throw new NullPointerException("Колода не может быть null");
        }

        List<Card> sortedDeck = new ArrayList<>(deck);
        int n = sortedDeck.size();

        for (int i = 0; i < n; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (sortedDeck.get(j).getUniqueValue() > sortedDeck.get(j + 1).getUniqueValue()) {
                    Card swap = sortedDeck.get(j);
                    sortedDeck.set(j, sortedDeck.get(j + 1));
                    sortedDeck.set(j + 1, swap);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        return sortedDeck;
    }
}
