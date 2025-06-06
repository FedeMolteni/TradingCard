package com.supsi.web.cardgames.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Getter @Setter @NoArgsConstructor @ToString
@Entity
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incrementale
    private int id;

    private String name;

    @Column(columnDefinition = "TEXT") // così è text e non varchar
    private String description;

    // Aggiunta questa annotation per sistemare l'errore di conversione da form a "Date" di java
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private String author;

    @Enumerated(EnumType.STRING)
    private CardCondition cardcondition;
    @Enumerated(EnumType.STRING)
    private CardType cardtype;

    @Lob // Contrassegna il campo "attachment" per l'archiviazione di oggetti binari di grandi dimensioni (BLOB).
    private byte[] attachment;

    @ManyToOne
    @JoinColumn(name = "user_id") // chiave esterna
    private User owner;

    public Card(int id, String name, String description, Date date, String author, CardCondition cardcondition, CardType cardtype,  byte[] attachment) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.author = author;
        this.cardcondition = cardcondition;
        this.cardtype = cardtype;
        this.attachment = attachment;
    }
}
