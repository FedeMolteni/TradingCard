package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.model.User;
import com.supsi.web.cardgames.service.CardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {
    @Autowired
    private CardService cardService;

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("cards", cardService.getAllCards());
        return "index";
    }

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    // uso questo endpoint per farmi restituire l'immagine per stamparlo nell'index (home page) e nei details)
    @GetMapping("/card/{id}/image")
    @ResponseBody
    public byte[] getCardImage(@PathVariable("id") int id) {
        Card card = cardService.findCardById(id);
        return card.getAttachment();
    }

    @GetMapping("/error")
    @ResponseBody
    public String showError(HttpServletRequest request) {
        Object status = request.getAttribute("javax.servlet.error.status_code");
        Object message = request.getAttribute("javax.servlet.error.message");
        return "Errore: codice " + status + " - messaggio: " + message;
    }

}
