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
            throw new IllegalArgumentException("Incomplete card data in saveCard");
        }
        // Assegna un ID univoco se non è già presente
        if (card.getId() == null) {
            card.setId(idGenerator.incrementAndGet());
        }
        // imposta un'immagine di default se manca, giusto per visualizzare qualcosa
        if (card.getImageUrl() == null || card.getImageUrl().isBlank()) {
            card.setImageUrl("https://placehold.co/180x230");
        }
        cards.add(card);
    }

    public void updateCard(long id, Card updatedCard) {
        Card existingCard = getCardById(id);
        if (existingCard != null) {
            // update del nome
            existingCard.setName(updatedCard.getName());
            // update della descrizione
            existingCard.setDescription(updatedCard.getDescription());
            // update della data di creazione
            existingCard.setDate(updatedCard.getDate());
            // update della condizione della carta
            existingCard.setCondition(updatedCard.getCondition());
            // update del tipo della carta
            existingCard.setCardType(updatedCard.getCardType());
            // update dell'immagine
            existingCard.setImageUrl(
                    (updatedCard.getImageUrl() == null || updatedCard.getImageUrl().isBlank())
                            ? "https://placehold.co/180x230"
                            : updatedCard.getImageUrl()
            );
            // update dell'autore
            existingCard.setAuthor(updatedCard.getAuthor());
        } else {
            throw new IllegalArgumentException("Card with ID " + id + " not found while updating.");
        }
    }

    public void deleteCard(int id) {
        if (id <= 0 || id > cards.size()) {
            throw new IllegalArgumentException("Card with ID " + id + " not found while removing.");
        }
        cards.remove(id - 1);
        idGenerator.decrementAndGet();
        for (Card card : cards) {
            if (card != null) {
                // riporto indietro tutti gli id delle carte così che sia uguale all'indice nella lista
                card.setId(card.getId() - 1);
            }
        }
    }


}
