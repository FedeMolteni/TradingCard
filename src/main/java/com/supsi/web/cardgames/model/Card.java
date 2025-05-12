package com.supsi.web.cardgames.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    @Column
    private String author;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_condition", columnDefinition = "VARCHAR(50)")
    private CardCondition condition;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_type", columnDefinition = "VARCHAR(50)")
    private CardType cardType;

    @Lob
    private byte[] attachment;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}