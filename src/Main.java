import cards.*;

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
        String sortAnswer = scanner.nextLine();
        if (sortAnswer.equalsIgnoreCase("Y")) {
            List<Card> sorted = DeckSorter.sortDeckByValue(cards);
            deck.printDeck(sorted);
        }

        System.out.println("Хотите искать карту? (Y/N): ");
        String searchAnswer = scanner.nextLine();
        if (searchAnswer.equalsIgnoreCase("Y")) {
            System.out.println("Выберите масть:");
            System.out.println("1. ♠ Пики (SPADES)");
            System.out.println("2. ♥ Червы (HEARTS)");
            System.out.println("3. ♦ Бубны (DIAMONDS)");
            System.out.println("4. ♣ Трефы (CLUBS)");
            System.out.print("Введите номер (1-4): ");
            int suitChoice = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\nВыберите ранг:");
            System.out.println("2, 3, 4, 5, 6, 7, 8, 9, 10, J, Q, K, A");
            System.out.print("Введите значение (2-10, J, Q, K, A): ");
            String rankInput = scanner.nextLine().toUpperCase();

            Suit selectedSuit = getSuitByChoice(suitChoice);
            Rank selectedRank = getRankByInput(rankInput);

            Card card = new Card(selectedSuit, selectedRank);
            List<Card> sorted = DeckSorter.sortDeckByValue(cards);
            if (CardSearcher.searchCard(sorted, card)) {
                System.out.println("Такая карта есть!");
            } else {
                System.out.println("Такой карты нет!");
            }
        }
    }

    private static Suit getSuitByChoice(int choice) {
        return switch (choice) {
            case 1 -> Suit.SPADES;
            case 2 -> Suit.HEARTS;
            case 3 -> Suit.DIAMONDS;
            case 4 -> Suit.CLUBS;
            default -> null;
        };
    }

    private static Rank getRankByInput(String input) {
        return switch (input) {
            case "2" -> Rank.TWO;
            case "3" -> Rank.THREE;
            case "4" -> Rank.FOUR;
            case "5" -> Rank.FIVE;
            case "6" -> Rank.SIX;
            case "7" -> Rank.SEVEN;
            case "8" -> Rank.EIGHT;
            case "9" -> Rank.NINE;
            case "10" -> Rank.TEN;
            case "J" -> Rank.JACK;
            case "Q" -> Rank.QUEEN;
            case "K" -> Rank.KING;
            case "A" -> Rank.ACE;
            default -> null;
        };
    }
}