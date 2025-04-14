package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.MainService;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.util.List;

@Controller
public class MainController {

    private final CardService cardService = new CardService();
    private final MainService mainService = new MainService();

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("cards", cardService.getCards());
        return "index"; // Thymeleaf prende index da templates
    }

    @GetMapping("/card/new")
    public ResponseEntity<Resource> newCard() {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(mainService.getNewCardFormPage());
    }

    @PostMapping("/card/new")
    public String createCard(Card card) {
        cardService.saveCard(card);
        return "redirect:/";
    }

    @GetMapping("/card/details/{id}")
    public String getCardDetails(@PathVariable int id, Model model) {
        List<Card> cards = cardService.getCards();

        if (id > cards.size()) {
            System.out.println(cards.size());
            return "redirect:/";
        }
        Card card = cards.get(id - 1);
        model.addAttribute("card", card);
        return "cardDetails";
    }

}

