package cards;

/**
 * Класс, представляющий игральную карту
 */
public class Card {
    private final Suit suit;
    private final Rank rank;;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public int getValue() {
        return rank.getValue();
    }

    @Override
    public String toString() {
        return rank.getSymbol() + suit.getSymbol();
    }

    public int getUniqueValue() {
        int suitMultiplier = switch (suit) {
            case SPADES -> 100;
            case HEARTS -> 200;
            case DIAMONDS -> 300;
            case CLUBS -> 400;
        };

        return suitMultiplier + rank.getValue();
    }
}
