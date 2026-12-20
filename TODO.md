# TODO

## Deck
- [ ] `deal()` returns a `List` for a single card. Consider `public Card deal()` instead; the
  four `deal()` calls in `TexasHoldEm` would change from `addAll` to `add`. API change, so do it
  on its own branch.
- [ ] Decide whether dealing from a deck with too few cards should throw `IllegalStateException`
  (the deck's state is the problem) instead of `IllegalArgumentException`.
- [ ] Add tests that check the text of the `deal()` error messages.

## Card
- [ ] `compareTo()` ignores suit, but `equals()` doesn't. Two cards of the same rank compare as
  equal without being equal, so sorted collections such as `TreeSet` drop one of them. Fix this
  before hand evaluation relies on sorting.

## Player
- [ ] `getHand()` returns the internal list and `setHand()` stores the caller's list, so other
  code can change a player's hand directly. Return a copy and copy on set, as was done for `Deck`.

## TexasHoldEm
- [ ] Pass a `Deck` in through the constructor instead of creating one, so tests can use a
  seeded deck and set up known hands.
- [ ] `toString()` hardcodes `\r\n`. Use `System.lineSeparator()` (or `\n`). The trailing line
  separator also adds a blank line when the output is printed with `println`.
- [ ] Finish `evaluatePlayerHands()`: find each player's best 5-card hand out of 7, rank hands,
  break ties and pick the winner(s). Consider a separate evaluator class that can be tested on
  fixed hands.
