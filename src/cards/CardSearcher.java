package cards;

import java.util.List;

/**
 * Класс для поиска карт в колоде с использованием бинарного поиска.
 * <p>
 * <b>Важно:</b> Данный класс реализует бинарный поиск, который работает
 * ТОЛЬКО на отсортированных списках. Перед вызовом метода {@link #searchCard(List, Card)}
 * убедитесь, что колода отсортирована (например, с помощью {@link DeckSorter#sortDeckByValue(List)}).
 * </p>
 *
 * <p>Алгоритм поиска основан на уникальном значении карты, которое вычисляется
 * методом {@link Card#getUniqueValue()}.</p>
 *
 * @version 1.0
 * @see Card#getUniqueValue()
 * @see DeckSorter#sortDeckByValue(List)
 */
public class CardSearcher {
    public static boolean searchCard(List<Card> deck, Card card) {
        int valueForSearch = card.getUniqueValue();
        int[] values = new int[deck.size()];
        for (int i = 0; i < deck.size(); i++) {
            values[i] = deck.get(i).getUniqueValue();
        }

        int low = 0;
        int high = deck.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (values[mid] > valueForSearch) {
                high = mid - 1;
            } else if (values[mid] < valueForSearch) {
                low = mid + 1;
            } else {
                return true;
            }
        }

        return false;
    }
}
