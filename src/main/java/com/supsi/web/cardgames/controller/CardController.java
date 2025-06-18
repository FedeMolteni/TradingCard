package com.supsi.web.cardgames.controller;



import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.model.CardCondition;
import com.supsi.web.cardgames.model.CardType;
import com.supsi.web.cardgames.model.User;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Controller
public class CardController {

    @Autowired
    private CardService cardService;
    @Autowired
    private UserService userService;

    // GET "/card/new"
    @GetMapping("/card/new")
    public String showSellFormPage(Model model) {
        model.addAttribute("card", new Card());
        model.addAttribute("titleString", "Sell a card");
        model.addAttribute("conditions", List.of(CardCondition.values()));
        model.addAttribute("cardtypes", List.of(CardType.values()));
        model.addAttribute("buttonName", "Add card");
        return "sellForm";
    }

    // POST "/card/new"
    @PostMapping("/card/new")
    public String saveNewCard(@ModelAttribute Card card, @RequestParam("attachmentFile") MultipartFile file) {
        try {
            if (!file.isEmpty()) {
                card.setAttachment(file.getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace(); // migliora con logger in produzione
        }

        // Aggiunto per settare l'owner della carta alla sua creazione
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userService.findUserByUsername(username);
        card.setOwner(user);

        cardService.saveCard(card);
        return "redirect:/";
    }

    // GET "/card/{id}"
    @GetMapping("/card/{id}")
    public String showCard(@PathVariable("id") int cardId, Model model) {
        Card card = cardService.findCardById(cardId);
        model.addAttribute("card", card);
        return "cardDetail";
    }

    // GET "/api/card/{id}/delete"
    @GetMapping("/card/{id}/delete")
    public String deleteCard(@PathVariable("id") int cardId) {
        cardService.deleteCard(cardId);
        return "redirect:/";
    }

    // GET "/api/card/{id}/edit"
    @GetMapping("/card/{id}/edit")
    public String editCard(@PathVariable("id") int cardId, Model model) {
        Card card = cardService.findCardById(cardId);
        model.addAttribute("card", card);
        model.addAttribute("titleString", "Modify the card");
        model.addAttribute("conditions", List.of(CardCondition.values()));
        model.addAttribute("cardtypes", List.of(CardType.values()));
        model.addAttribute("buttonName", "Save the changes");
        return "editForm";
    }

    @PostMapping("/card/{id}/edit")
    public String updateCard(
            @PathVariable("id") int cardId,
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("date") @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @RequestParam("author") String author,
            @RequestParam("cardcondition") CardCondition cardcondition,
            @RequestParam("cardtype") CardType cardtype,
            @RequestParam(value = "attachmentFile", required = false) MultipartFile file
    ) {
        Card existingCard = cardService.findCardById(cardId);
        if (existingCard == null) return "redirect:/error";

        try {
            if (file != null && !file.isEmpty()) {
                existingCard.setAttachment(file.getBytes());
            }
            // Altrimenti mantieni immagine precedente
        } catch (Exception e) {
            e.printStackTrace();
        }

        existingCard.setName(name);
        existingCard.setDescription(description);
        existingCard.setDate(date);
        existingCard.setAuthor(author);
        existingCard.setCardcondition(cardcondition);
        existingCard.setCardtype(cardtype);

        cardService.updateCard(existingCard);
        return "redirect:/";
    }

}

