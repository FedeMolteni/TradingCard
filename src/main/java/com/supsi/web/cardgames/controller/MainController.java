package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.model.CardCondition;
import com.supsi.web.cardgames.model.CardType;
import com.supsi.web.cardgames.request.CardFormRequest;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.MainService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
public class MainController {

    private final CardService cardService = new CardService();
    private final MainService mainService = new MainService();

    public MainController() {}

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
    // con createCard(@ModelAttribute Card card, @RequestParam("attachment") MultipartFile file)
    // quando cerco di aggiungere una carta, Spring, fallisce nel tentativo di costruire l'oggetto Card,
    // cerca di popolare l'oggetto Card, incluso il campo attachment: byte[], ma nel form HTML viene passato un MultipartFile
//    @PostMapping("/card/new")
//    public String createCard(@ModelAttribute Card card, @RequestParam("attachment") MultipartFile file) {
//        try {
//            if (file != null && !file.isEmpty()) {
//                card.setAttachment(file.getBytes());
//            }
//        } catch (IOException e) {
//            System.out.println("POST /card/new --> Error in uploading file");
//            e.printStackTrace();
//        }
//        cardService.saveCard(card);
//        return "redirect:/";
//    }

    @PostMapping("/card/new")
    public String createCard(@ModelAttribute CardFormRequest request) throws IOException {
        byte[] attachmentBytes = null;
        if (request.getAttachment() != null && !request.getAttachment().isEmpty()) {
            attachmentBytes = request.getAttachment().getBytes();
        }

        Card card = new Card(null, request.getName(), request.getDescription(), request.getDate(),
                request.getAuthor(), request.getCondition(), request.getCardType(), attachmentBytes);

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

//    // f. POST /card/{id}/edit
//    // Non viene gestito correttamente il MultipartFile con l'oggetto card (soluzione sotto)
//    @PostMapping("/card/{id}/edit")
//    public String updateCard(@PathVariable int id, @ModelAttribute Card card, @RequestParam("attachment") MultipartFile file) {
//        try {
//            if (file != null && !file.isEmpty()) {
//                card.setAttachment(file.getBytes());
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        cardService.updateCard(id, card);
//        return "redirect:/";
//    }

    // f. POST /card/{id}/edit
    // riceve un oggetto CardFormRequest (anziché direttamente un Card) quando viene inviato il modulo con il file allegato.
    // Poi, una volta ricevuti i dati, vengono trasformati nell' oggetto Card
    @PostMapping("/card/{id}/edit")
    public String updateCard(@PathVariable int id, @ModelAttribute CardFormRequest cardFormRequest) {
        try {
            // Creiamo un oggetto Card a partire dal CardFormRequest
            Card card = new Card();
            card.setName(cardFormRequest.getName());
            card.setDescription(cardFormRequest.getDescription());
            card.setDate(cardFormRequest.getDate());
            card.setAuthor(cardFormRequest.getAuthor());
            card.setCondition(cardFormRequest.getCondition());
            card.setCardType(cardFormRequest.getCardType());

            // Gestione dell'immagine allegata
            if (cardFormRequest.getAttachment() != null && !cardFormRequest.getAttachment().isEmpty()) {
                card.setAttachment(cardFormRequest.getAttachment().getBytes());
            }

            // Aggiorniamo la card nel database
            cardService.updateCard(id, card);
        } catch (IOException e) {
            System.err.println("POST /card/{id}/edit --> Errore nell'update della carta");
            e.printStackTrace();
        }
        return "redirect:/";
    }


    // controller che restituisce i byte dell'immagine per una certa carta di modo da
    // poterla stampare a schermo
    @GetMapping("/card/{id}/image")
    @ResponseBody
    public ResponseEntity<byte[]> getCardImage(@PathVariable int id) {
        Card card = cardService.getCards().get(id - 1);
        byte[] image = card.getAttachment();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG);

        return new ResponseEntity<>(image, headers, HttpStatus.OK);
    }

    // g. GET /card/{id}/delete
    @GetMapping("/card/{id}/delete")
    public String deleteCard(@PathVariable int id) {
        cardService.deleteCard(id);
        return "redirect:/";
    }

    // h. GET /register
    @GetMapping("/register")
    public String registerPage() {
        return "login";
    }
}
