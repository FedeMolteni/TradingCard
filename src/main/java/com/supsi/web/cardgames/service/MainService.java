package com.supsi.web.cardgames.service;

import com.supsi.web.cardgames.model.Card;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.stream.Collectors;

public class MainService {
    public String getAndPopulateHTMLHomePage(List<Card> cards){
        Resource resource = new ClassPathResource("templates/index.html");
        String file = null;
        try {
            file = resource.getContentAsString(Charset.defaultCharset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(cards);
        String cardArticles = cards.stream()
                .map(card ->
                        "<article>\n" +
                                "    <h3>" + card.getName() + "</h3>\n" +
                                "    <p>Condition: " + card.getCondition() + "</p>\n" +
                                "    <a href=\"cardSale1Details.html\">\n" +
                                "        <img src=\"\">\n" +
                                "    </a>\n" +
                                "</article>"
                )
                .collect(Collectors.joining("\n"));

        file = file.replace("$$cards", cardArticles);
        return file;
    }

    public Resource getNewCardFormPage(){
        return new ClassPathResource("templates/cardSaleForm.html");
    }
}


