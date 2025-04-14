package com.supsi.web.cardgames.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class MainService {
    public Resource getNewCardFormPage(){
        return new ClassPathResource("templates/cardSaleForm.html");
    }
}


