package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.repository.CardRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Getter
@Service
public class CardService {
    private final CardRepository cardRepository;

    @Autowired
    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card saveCard(Card card) {
        return cardRepository.save(card);
    }

    public void updateCard(Card updatedCard) {
        if (cardRepository.existsById(updatedCard.getId())) {
            cardRepository.save(updatedCard);
        } else
            throw new IllegalArgumentException("Card with ID: " + updatedCard.getId() + " not found");
    }

    public void deleteCard(int id) {
        cardRepository.deleteById(id);
    }

    public Card findCardById(int cardId) {
        Optional<Card> card = cardRepository.findById(cardId);
        return card.orElse(null);
    }

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }
}

