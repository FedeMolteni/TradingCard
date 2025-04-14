package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.model.CardCondition;
import com.supsi.web.cardgames.model.CardType;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.MainService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MainController {

    private final CardService cardService = new CardService();
    private final MainService mainService = new MainService();

    // a. GET /
    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("cards", cardService.getCards());
        return "index";
    }

    // b. GET /card/{id}
    @GetMapping("/card/{id}")
    public String getCardDetails(@PathVariable int id, Model model) {
        List<Card> cards = cardService.getCards();

        if (id < 0 || id > cards.size()) {
            return "redirect:/";
        }

        Card card = cards.get(id - 1);
        model.addAttribute("card", card);
        return "cardDetails";
    }

    // c. GET /card/new
    @GetMapping("/card/new")
    public String newCardForm(Model model) {
        model.addAttribute("card", new Card());
        model.addAttribute("conditions", CardCondition.values());
        model.addAttribute("cardTypes", CardType.values());
        return "cardSaleForm";
    }

    // d. POST /card/new
    @PostMapping("/card/new")
    public String createCard(@ModelAttribute Card card) {
        cardService.saveCard(card);
        return "redirect:/";
    }

    // e. GET /card/{id}/edit
    @GetMapping("/card/{id}/edit")
    public String editCardForm(@PathVariable int id, Model model) {
        List<Card> cards = cardService.getCards();

        if (id < 0 || id > cards.size()) {
            return "redirect:/";
        }

        Card card = cards.get(id - 1);
        model.addAttribute("card", card);
        model.addAttribute("conditions", CardCondition.values());
        model.addAttribute("cardTypes", CardType.values());
        return "cardSaleForm"; //  stesso form per edit e create
    }

    // f. POST /card/{id}/edit
    @PostMapping("/card/{id}/edit")
    public String updateCard(@PathVariable int id, @ModelAttribute Card card) {
        cardService.updateCard(id, card);
        return "redirect:/";
    }

//    // g. GET /card/{id}/delete
//    @GetMapping("/card/{id}/delete")
//    public String deleteCard(@PathVariable int id) {
//        cardService.deleteCard(id);
//        return "redirect:/";
//    }

    // h. GET /register
    @GetMapping("/register")
    public String registerPage() {
        return "login";
    }
}
