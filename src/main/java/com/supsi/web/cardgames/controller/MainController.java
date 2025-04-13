package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.MainService;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;

@Controller
public class MainController {

    private final CardService cardService = new CardService();
    private final MainService mainService = new MainService();

    @GetMapping("/")
    public ResponseEntity<String> index() throws IOException {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(mainService.getAndPopulateHTMLHomePage(cardService.getCards()));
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
}

