package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;

import java.util.ArrayList;
import java.util.List;

public class CardService {

    List<Card> cards = new ArrayList<>();



    public List<Card> getCards() {
        return cards;
    }

    public void saveCard(Card card) {
        cards.add(card);
    }

}

