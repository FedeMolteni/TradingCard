package com.supsi.web.cardgames.request;

import com.supsi.web.cardgames.model.CardCondition;
import com.supsi.web.cardgames.model.CardType;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import java.util.Date;

/*
    Rappresenta solo i dati necessari per la richiesta HTTP, ad esempio il form dell'utente.
    Non deve rispettare le stesse regole dell'entità!
    Perchè Spring non sa convertire MultipartFile --> byte[] in automatico in un @ModelAttribute
 */

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class CardFormRequest {
    private String name;
    private String description;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private String author;
    private CardCondition condition;
    private CardType cardType;
    private MultipartFile attachment;
}

