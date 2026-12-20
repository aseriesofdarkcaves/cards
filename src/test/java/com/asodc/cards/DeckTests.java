package com.asodc.cards;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class DeckTests {
    public static final int FULL_DECK_SIZE = 52;
    private static final long SEED = 42L;
    public static final String FULL_DECK_MESSAGE = "Expected 52 cards in the deck";
    public static final String INCORRECT_DEAL_MESSAGE = "An incorrect number of cards have been dealt";

    @Test
    public void deckConstruction() {
        // Using a Set allows us to check the Deck has 52 unique Cards
        Set<Card> cardSet = new HashSet<>(new Deck().deal(FULL_DECK_SIZE));
        Assertions.assertEquals(FULL_DECK_SIZE, cardSet.size(), FULL_DECK_MESSAGE);
    }

    @Test
    public void sameSeedGivesSameOrder() {
        List<Card> first = new Deck(new Random(SEED)).deal(FULL_DECK_SIZE);
        List<Card> second = new Deck(new Random(SEED)).deal(FULL_DECK_SIZE);
        Assertions.assertEquals(first, second, "Decks with the same seed should deal in the same order");
    }

    @Test
    public void newDeckIsShuffled() {
        List<Card> dealt = new Deck(new Random(SEED)).deal(FULL_DECK_SIZE);
        Assertions.assertNotEquals(unshuffledOrder(), dealt, "A new Deck should not be in suit-then-rank order");
    }

    @Test
    public void shuffleChangesOrder() {
        Deck shuffledTwice = new Deck(new Random(SEED));
        shuffledTwice.shuffle();
        List<Card> shuffledOnce = new Deck(new Random(SEED)).deal(FULL_DECK_SIZE);

        Assertions.assertNotEquals(shuffledOnce, shuffledTwice.deal(FULL_DECK_SIZE),
                "shuffle() should change the order of the Deck");
    }

    private static List<Card> unshuffledOrder() {
        List<Card> ordered = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                ordered.add(new Card(rank, suit));
            }
        }
        return ordered;
    }

    @Test
    public void dealSingleCard() {
        Deck deck = new Deck();
        List<Card> hand = deck.deal();
        Assertions.assertEquals(1, hand.size(), INCORRECT_DEAL_MESSAGE);

        Assertions.assertEquals(FULL_DECK_SIZE - 1, deck.size(), INCORRECT_DEAL_MESSAGE);
    }

    @Test
    public void dealMultipleCards() {
        // fixed counts: a small deal, a typical hand and the whole deck
        for (int cardsToDeal : new int[]{2, 5, FULL_DECK_SIZE}) {
            Deck deck = new Deck();
            List<Card> hand = deck.deal(cardsToDeal);
            Assertions.assertEquals(cardsToDeal, hand.size(), INCORRECT_DEAL_MESSAGE);

            Assertions.assertEquals(FULL_DECK_SIZE - cardsToDeal, deck.size(), INCORRECT_DEAL_MESSAGE);
        }
    }

    @Test
    public void dealZeroOrLessCards() {
        for (int i = 0; i >= -1; i--) {
            dealCardsAndCaptureException(i);
        }
    }

    private void dealCardsAndCaptureException(int numbersOfCards) {
        Exception exception = Assertions.assertThrows(Exception.class, () -> {
            Deck deck = new Deck();
            deck.deal(numbersOfCards);
        });
        Assertions.assertInstanceOf(IllegalArgumentException.class, exception, "Incorrect or no Exception was thrown");
    }

    @Test
    public void dealMoreThanFullDeck() {
        Deck deck = new Deck();
        Assertions.assertThrows(IllegalArgumentException.class, () -> deck.deal(FULL_DECK_SIZE + 1));
        // a rejected deal must not remove any cards
        Assertions.assertEquals(FULL_DECK_SIZE, deck.size(), FULL_DECK_MESSAGE);
    }

    @Test
    public void dealFromEmptyDeck() {
        Deck deck = new Deck();
        deck.deal(FULL_DECK_SIZE);
        Assertions.assertThrows(IllegalArgumentException.class, deck::deal);
        Assertions.assertEquals(0, deck.size(), INCORRECT_DEAL_MESSAGE);
    }
}
