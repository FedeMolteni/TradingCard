package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    public List<Card> getCards() {
        return cardRepository.findAll();
    }

    public Optional<Card> getCardById(Long id) {
        return cardRepository.findById(id);
    }

    public Card saveCard(Card card) {
        return cardRepository.save(card);
    }

    public Card updateCard(Long id, Card updatedCard) {
        return cardRepository.findById(id).map(existingCard -> {
            existingCard.setName(updatedCard.getName());
            existingCard.setDescription(updatedCard.getDescription());
            existingCard.setDate(updatedCard.getDate());
            existingCard.setCondition(updatedCard.getCondition());
            existingCard.setCardType(updatedCard.getCardType());
            existingCard.setAttachment(updatedCard.getAttachment());
            existingCard.setAuthor(updatedCard.getAuthor());
            return cardRepository.save(existingCard);
        }).orElseThrow(() -> new IllegalArgumentException("Card with ID " + id + " not found."));
    }

    public void deleteCard(Long id) {
        cardRepository.deleteById(id);
    }
}
