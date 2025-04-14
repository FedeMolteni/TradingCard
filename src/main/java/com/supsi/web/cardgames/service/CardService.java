package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class CardService {

    @Getter
    private final List<Card> cards = new ArrayList<>();
    // Per assegnare id univoci
    private final AtomicLong idGenerator = new AtomicLong();

    public Card getCardById(Long id) {
        return cards.stream()
                .filter(card -> card.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void saveCard(Card card) {
        // PER CONTROLLO:
        System.out.println(card.toString());
        if (card.getName() == null || card.getCondition() == null || card.getCardType() == null) {
            throw new IllegalArgumentException("Incomplete card data");
        }
        // Assegna un ID univoco se non è già presente
        if (card.getId() == null) {
            card.setId(idGenerator.incrementAndGet());
        }
        // imposta un'immagine di default se manca (da provare)
        if (card.getImageUrl() == null || card.getImageUrl().isBlank()) {
            card.setImageUrl("https://via.placeholder.com/180x230?text=No+Image");
        }
        cards.add(card);
    }

    public void updateCard(long id, Card updatedCard) {
        Card existingCard = getCardById(id);
        if (existingCard != null) {
            existingCard.setName(updatedCard.getName());
            existingCard.setCondition(updatedCard.getCondition());
            existingCard.setCardType(updatedCard.getCardType());
            existingCard.setImageUrl(
                    (updatedCard.getImageUrl() == null || updatedCard.getImageUrl().isBlank())
                            ? "https://via.placeholder.com/180x230?text=No+Image"
                            : updatedCard.getImageUrl()
            );
        } else {
            throw new IllegalArgumentException("Card with ID " + id + " not found.");
        }
    }

}
