package com.supsi.web.cardgames.controller;

import com.supsi.web.cardgames.model.Card;
import com.supsi.web.cardgames.model.CardCondition;
import com.supsi.web.cardgames.model.CardType;
import com.supsi.web.cardgames.model.User;
import com.supsi.web.cardgames.request.CardFormRequest;
import com.supsi.web.cardgames.service.CardService;
import com.supsi.web.cardgames.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@Controller
public class MainController {

    @Autowired
    private CardService cardService;
    @Autowired
    private UserService userService;

    public MainController() {}

    // a. GET /
    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("cards", cardService.getCards());
        return "index";
    }

    // b. GET /card/{id}
    @GetMapping("/card/{id}")
    public String getCardDetails(@PathVariable Long id, Model model) {
        Optional<Card> optionalCard = cardService.getCardById(id);
        if (optionalCard.isEmpty()) {
            return "redirect:/";
        }
        model.addAttribute("card", optionalCard.get());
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
    public String createCard(@ModelAttribute CardFormRequest request, @SessionAttribute("user") User currentUser) {
        try {
            Card card = convertFormToCard(request, currentUser);
            card.setUser(currentUser); // setto l'utente per la determinata carta
            cardService.saveCard(card);
        } catch (IOException e) {
            System.out.println("POST /card/new --> Error in creating a new card");
            e.printStackTrace();
        }
        return "redirect:/";
    }

    // e. GET /card/{id}/edit
    @GetMapping("/card/{id}/edit")
    public String editCardForm(@PathVariable Long id, Model model) {
        Optional<Card> optionalCard = cardService.getCardById(id);
        if (optionalCard.isEmpty()) {
            return "redirect:/";
        }

        model.addAttribute("card", optionalCard.get());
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
    public String updateCard(@PathVariable Long id, @ModelAttribute CardFormRequest cardFormRequest, @SessionAttribute("user") User currentUser) {
        try {
            Card updatedCard = convertFormToCard(cardFormRequest, currentUser);
            cardService.updateCard(id, updatedCard);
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
    public ResponseEntity<byte[]> getCardImage(@PathVariable Long id) {
        Optional<Card> optionalCard = cardService.getCardById(id);

        if (optionalCard.isEmpty() || optionalCard.get().getAttachment() == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        byte[] image = optionalCard.get().getAttachment();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG);

        return new ResponseEntity<>(image, headers, HttpStatus.OK);
    }

    // g. GET /card/{id}/delete
    @GetMapping("/card/{id}/delete")
    public String deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
        return "redirect:/";
    }

    // h. GET /register
    @GetMapping("/register")
    public String registerPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, HttpSession session) {
        Optional<User> user = userService.findByUsername(username);
        if (user.isPresent()) {
            session.setAttribute("user", user);
            return "redirect:/";
        }
        return "login"; // login fallito
    }


    // Metodo privato per convertire CardFormRequest in Card
    private Card convertFormToCard(CardFormRequest request, User user) throws IOException {
        byte[] attachment = null;
        if (request.getAttachment() != null && !request.getAttachment().isEmpty()) {
            attachment = request.getAttachment().getBytes();
        }

        return new Card(null,
                request.getName(),
                request.getDescription(),
                request.getDate(),
                request.getAuthor(),
                request.getCondition(),
                request.getCardType(),
                attachment,
                user
        );
    }
}
