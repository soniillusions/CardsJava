import cards.Card;
import cards.Deck;
import cards.DeckSorter;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    static void main() {
        Deck deck = new Deck();

        System.out.print("Сколько карт вы хотите взять?: ");
        int amount = scanner.nextInt();
        scanner.nextLine();

        List<Card> cards = deck.getCards(amount);
        deck.printDeck(cards);

        System.out.print("Хотите отсортировать карты? (Y/N): ");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("Y")) {
            List<Card> sorted = DeckSorter.sortDeckByValue(cards);
            deck.printDeck(sorted);
        }
    }
}