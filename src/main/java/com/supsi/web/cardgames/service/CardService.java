package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;

import java.util.ArrayList;
import java.util.List;

public class CardService {

    private final List<Card> cards = new ArrayList<>();

    public List<Card> getCards() {
        return cards;
    }

    public void saveCard(Card card) {
        if (card.getName() == null || card.getCondition() == null || card.getCardType() == null) {
            throw new IllegalArgumentException("Incomplete card data");
        }
        cards.add(card);
    }
}

