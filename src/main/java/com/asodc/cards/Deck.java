package com.asodc.cards;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * A standard deck of 52 playing Cards: one of each Rank in each Suit.
 * <p>
 * The Deck is shuffled when it is created. Cards are dealt from the top of the Deck, which is the start of its
 * internal list, and dealt Cards are removed from the Deck.
 */
public final class Deck {
    private final List<Card> cards = new ArrayList<>();
    private final Random random;

    /**
     * Create a standard Deck containing 52 distinct Cards in a random order.
     */
    public Deck() {
        this(new Random());
    }

    /**
     * Create a standard Deck containing 52 distinct Cards, shuffled with the given source of randomness.
     * Decks created with Randoms that have the same seed contain their Cards in the same order.
     *
     * @param random the source of randomness used for every shuffle of this Deck
     */
    Deck(Random random) {
        this.random = Objects.requireNonNull(random, "random must not be null");
        initialiseCards();
        shuffle();
    }

    private void initialiseCards() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    /**
     * Shuffle the Deck.
     */
    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    /**
     * Deal a single Card from the top of the Deck, reducing the Cards in the Deck by one.
     *
     * @return a List containing the dealt card
     */
    public List<Card> deal() {
        return deal(1);
    }

    /**
     * Deal one or more cards from the top of the Deck, reducing the Cards in the Deck by the number of Cards dealt.
     *
     * @param numberOfCards the number of cards to deal
     * @return a List containing the dealt card(s)
     */
    public List<Card> deal(int numberOfCards) {
        if (numberOfCards <= 0)
            throw new IllegalArgumentException(
                    "Invalid number of cards to deal: " + numberOfCards + " (must be at least 1)");

        if (numberOfCards > cards.size())
            throw new IllegalArgumentException(
                    "Can't deal " + numberOfCards + " card(s): only " + cards.size() + " left in the deck");

        List<Card> cardsToReturn = new ArrayList<>();

        for (int i = 0; i < numberOfCards; i++) {
            cardsToReturn.add(cards.remove(0));
        }
        return cardsToReturn;
    }

    /**
     * The number of Cards remaining in the Deck.
     *
     * @return the number of Cards remaining in the Deck
     */
    public int size() {
        return cards.size();
    }

    @Override
    public String toString() {
        return "Deck[" + cards.size() + " cards]";
    }

    // equals() and hashCode() are deliberately not overridden.
    // A Deck is a mutable object with its own identity: two separate Decks are different decks,
    // even if their cards happen to be in the same order. Content-based equality would also make
    // the hash code change every time a card is dealt or the Deck is shuffled, which breaks
    // HashSet and HashMap. The default identity-based implementations are the correct ones.
}
